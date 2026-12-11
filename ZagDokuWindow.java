import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.net.URL;
import java.util.Random;
import java.util.function.Supplier;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.JComboBox;


class ZagDokuWindow extends JFrame {
    private static final String CONTROLS = "Click a tile to cycle through Spike, X, and empty.";
    private static final String WELCOME_CARD = "welcome";
    private static final String PUZZLE_CARD = "puzzle";
    private static final Color[] REGION_COLORS = {
        new Color(255, 207, 211),
        new Color(255, 220, 179),
        new Color(250, 239, 172),
        new Color(197, 232, 195),
        new Color(190, 220, 251),
        new Color(223, 206, 248),
        new Color(178, 235, 230),
        new Color(245, 200, 235),
        new Color(215, 215, 215)
    };

    private static final int ICON_HEIGHT = 36;
    private static final ImageIcon SPIKE_ICON = loadIcon("spike.png");
    private static final ImageIcon X_ICON = loadIcon("x.png");

    @SuppressWarnings("unchecked")
    private static final Supplier<String[][]>[] NORMAL_PUZZLES = new Supplier[] {
        Level::firstPuzzle, Level::normalPuzzle2
    };
    @SuppressWarnings("unchecked")
    private static final Supplier<String[][]>[] HARD_PUZZLES = new Supplier[] {
        Level::hardPuzzle1, Level::hardPuzzle2
    };
    @SuppressWarnings("unchecked")
    private static final Supplier<String[][]>[] ULTRA_HARD_PUZZLES = new Supplier[] {
        Level::ultraHardPuzzle1, Level::ultraHardPuzzle2
    };

    private final ZagDoku game;
    private final Random random = new Random();
    private final CardLayout cards = new CardLayout();
    private final JPanel screens = new JPanel(cards);
    private final JPanel puzzleScreen = new JPanel(new BorderLayout(0, 10));
    private final JLabel status = new JLabel(CONTROLS);
    private final JLabel livesLabel = new JLabel("Lives: 3");
    private final JLabel feedbackLabel = new JLabel(" ");
    private javax.swing.Timer feedbackTimer;
    private final JButton next = new JButton("Next");
    private final JTextField nameField = new JTextField(15);
    private final String[] animalNames = {"Cat", "Dog", "Bunny", "Panda"};
    private final String[] animalIcons = {"🐱", "🐶", "🐰", "🐼"};
    
    private final JComboBox<String> animalSelector =
    		new JComboBox<>(animalNames);
    private String currentDifficulty;
    private Supplier<String[][]>[] currentPuzzles;
    private int currentIndex;
    private Board board;
    private JButton[][] tiles = new JButton[0][0];
    private boolean spikeSelected = true;

    ZagDokuWindow(ZagDoku game, Board board) {
        super("ZagDoku");
        this.game = game;
        this.board = board;

        puzzleScreen.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        next.setVisible(false);
        next.addActionListener(event ->
            startPuzzle(currentDifficulty, currentPuzzles,
                (currentIndex + 1) % currentPuzzles.length));
        screens.add(createWelcomeScreen(), WELCOME_CARD);
        screens.add(puzzleScreen, PUZZLE_CARD);

        setContentPane(screens);
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent event) {
                game.endGame();
            }
        });
        showWelcome();
    }

    private JPanel createWelcomeScreen() {
        JPanel welcome = new JPanel();
        welcome.setLayout(new BoxLayout(welcome, BoxLayout.Y_AXIS));
        welcome.setBorder(BorderFactory.createEmptyBorder(40, 60, 40, 60));

        JLabel title = new JLabel("ZagDoku", SwingConstants.CENTER);
        title.setFont(title.getFont().deriveFont(Font.BOLD, 36f));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        welcome.add(title);
        welcome.add(Box.createVerticalStrut(24));
        JLabel animalLabel = new JLabel("Choose your animal: ");
        animalLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        welcome.add(animalLabel);
        
        animalSelector.setMaximumSize(new Dimension(200, 30));;
        animalSelector.setAlignmentX(Component.CENTER_ALIGNMENT);
        welcome.add(animalSelector);
        
        welcome.add(Box.createVerticalStrut(20));
        
        
        JLabel nameLabel = new JLabel("Enter your name: ");
        nameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        welcome.add(nameLabel);
        
        nameField.setMaximumSize(new Dimension(200, 30));
        nameField.setAlignmentX(Component.CENTER_ALIGNMENT);
        welcome.add(nameField);
        
        welcome.add(Box.createVerticalStrut(20));

        welcome.add(createDifficultyButton("Normal", NORMAL_PUZZLES));
        welcome.add(Box.createVerticalStrut(10));
        welcome.add(createDifficultyButton("Hard", HARD_PUZZLES));
        welcome.add(Box.createVerticalStrut(10));
        welcome.add(createDifficultyButton("Ultra Hard", ULTRA_HARD_PUZZLES));
        return welcome;
    }

    private JButton createDifficultyButton(String label, Supplier<String[][]>[] puzzles) {
        JButton button = new JButton(label);
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        Dimension size = new Dimension(180, 44);
        button.setPreferredSize(size);
        button.setMaximumSize(size);
        button.addActionListener(event -> {
            String name = nameField.getText().trim();
            
            if(!name.isEmpty()) {
            	game.player.setName(name);
            }
            int selectedIndex = animalSelector.getSelectedIndex();
            String selectedIcon = animalIcons[selectedIndex];
            
            game.player.setIcon(selectedIcon);
            
            startPuzzle(label, puzzles, random.nextInt(puzzles.length));
        });
        return button;
    }

    private void showWelcome() {
        cards.show(screens, WELCOME_CARD);
        setTitle("ZagDoku");
        resizeToCard(screens.getComponent(0));
    }

    private void startPuzzle(String difficulty, Supplier<String[][]>[] puzzles, int index) {
        currentDifficulty = difficulty;
        currentPuzzles = puzzles;
        currentIndex = index;
        board = new Board(puzzles[index].get());
        game.board = board;
        buildPuzzleScreen(difficulty);
        game.displayBoard();
        showWin(false);
        cards.show(screens, PUZZLE_CARD);
        setTitle("ZagDoku - " + difficulty);
        resizeToCard(puzzleScreen);
    }

    private void resizeToCard(Component card) {
        // CardLayout sizes to its largest card, so size to the visible one instead.
        screens.setPreferredSize(card.getPreferredSize());
        pack();
        setLocationRelativeTo(null);
    }

    private void buildPuzzleScreen(String difficulty) {
        puzzleScreen.removeAll();
        int size = board.getSize();
        tiles = new JButton[size][size];

        JPanel header = new JPanel(new BorderLayout());

        JLabel title = new JLabel(difficulty
            + ": One Spike per row, column, and region. Spikes cannot touch.");

        header.add(title, BorderLayout.WEST);

        livesLabel.setFont(new Font("Dialog", Font.BOLD, 16));
        header.add(livesLabel, BorderLayout.EAST);

        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));

        topPanel.add(header);

        feedbackLabel.setForeground(Color.RED);
        feedbackLabel.setFont(new Font("Dialog", Font.BOLD, 14));
        feedbackLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        topPanel.add(feedbackLabel);

        puzzleScreen.add(topPanel, BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridLayout(size, size, 3, 3));
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                tiles[row][col] = createTile(row, col);
                grid.add(tiles[row][col]);
            }
        }
        puzzleScreen.add(grid, BorderLayout.CENTER);

        JButton menu = new JButton("Menu");
        menu.addActionListener(event -> showWelcome());
        JButton spikeButton = new JButton("Spike");
        JButton xButton = new JButton("X");
        
        spikeButton.addActionListener(event ->{
        	spikeSelected = true;
        	status.setText("Selected: Spike");
        });
        xButton.addActionListener(event -> {
        	spikeSelected = false;
        	status.setText("Selected: X");
        });

        JPanel playerInfo = new JPanel(new java.awt.FlowLayout(
        	    java.awt.FlowLayout.RIGHT, 5, 0));

        	JLabel animalLabel = new JLabel(game.player.getIcon());
        	animalLabel.setFont(new Font("Dialog", Font.PLAIN, 28));

        	JLabel playerLabel = new JLabel(
        	    "Player: " + game.player.getName());

        	playerLabel.setFont(new Font("Dialog", Font.PLAIN, 13));

        	playerInfo.add(animalLabel);
        	playerInfo.add(playerLabel);

        JPanel buttons = new JPanel(new GridLayout(1, 5, 6, 0));
        buttons.add(menu);
        buttons.add(spikeButton);
        buttons.add(xButton);
        buttons.add(next);
        buttons.add(playerInfo);

        JPanel footer = new JPanel(new BorderLayout(10, 0));
        footer.add(status, BorderLayout.CENTER);
        footer.add(buttons, BorderLayout.EAST);

        puzzleScreen.add(footer, BorderLayout.SOUTH);

        puzzleScreen.revalidate();
        puzzleScreen.repaint();
    }

    private JButton createTile(int row, int col) {
        Cell cell = board.getCell(row, col);
        JButton button = new JButton();
        button.setPreferredSize(new Dimension(74, 52));
        button.setMargin(new Insets(0, 0, 0, 0));
        button.setBackground(REGION_COLORS[(cell.getRegion() - 'A') % REGION_COLORS.length]);
        button.setOpaque(true);
        button.setEnabled(!cell.isLocked());
        button.addActionListener(event -> game.submitMove(row, col, spikeSelected));
        return button;
    }

    void refreshTiles() {
    	
    	livesLabel.setText("Lives: " + game.player.getLives());
        for (int row = 0; row < tiles.length; row++) {
            for (int col = 0; col < tiles[row].length; col++) {
                Cell cell = board.getCell(row, col);
                JButton tile = tiles[row][col];
                ImageIcon icon = tileIcon(cell);
                tile.setIcon(icon);
                // Locked starting spikes are disabled buttons; keep their image in full color.
                tile.setDisabledIcon(icon);
                tile.setText(icon != null || cell.isEmpty() ? regionText(cell) : tileText(cell));
            }
        }
    }

    private static ImageIcon loadIcon(String name) {
        URL resource = ZagDokuWindow.class.getResource("/icns/" + name);
        ImageIcon raw = resource != null ? new ImageIcon(resource) : new ImageIcon("icns/" + name);
        if (raw.getIconWidth() <= 0) {
            return null; // Image missing: tiles fall back to text.
        }
        return new ImageIcon(raw.getImage().getScaledInstance(-1, ICON_HEIGHT, Image.SCALE_SMOOTH));
    }

    private ImageIcon tileIcon(Cell cell) {
        if (cell.hasSpike()) {
            return SPIKE_ICON;
        }
        if (cell.isEmpty()) {
            return null;
        }
        return X_ICON;
    }

    private String regionText(Cell cell) {
        return String.valueOf(cell.getRegion());
    }

    void showWin(boolean won) {
        status.setText(won ? "Puzzle solved!" : CONTROLS);
        next.setVisible(won);
    }
    void showGameOver() {
        status.setText("GAME OVER! You ran out of lives.");

        next.setVisible(false);

        for (int row = 0; row < tiles.length; row++) {
            for (int col = 0; col < tiles[row].length; col++) {
                tiles[row][col].setEnabled(false);
            }
        }
    }

    private String tileText(Cell cell) {
        String region = String.valueOf(cell.getRegion());
        if (cell.hasSpike()) {
            return region + " Spike";
        }
        if (cell.isEmpty()) {
            return region;
        }
        return region + " X";
    }
    void showInvalidMove() {

        feedbackLabel.setText("WRONG LOCATION! -1 LIFE");

        if (feedbackTimer != null) {
            feedbackTimer.stop();
        }

        feedbackTimer = new javax.swing.Timer(2000, event -> {
            feedbackLabel.setText(" ");
        });

        feedbackTimer.setRepeats(false);
        feedbackTimer.start();
    }
}
