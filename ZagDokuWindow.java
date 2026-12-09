import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

class ZagDokuWindow extends JFrame {
    private static final String CONTROLS = "Click a tile to cycle through Spike, X, and empty.";
    private static final Color[] REGION_COLORS = {
        new Color(255, 207, 211),
        new Color(255, 220, 179),
        new Color(250, 239, 172),
        new Color(197, 232, 195),
        new Color(190, 220, 251),
        new Color(223, 206, 248)
    };

    private final Board board;
    private final JButton[][] tiles;
    private final JLabel status = new JLabel(CONTROLS);

    ZagDokuWindow(ZagDoku game, Board board) {
        super("ZagDoku");
        this.board = board;
        int size = board.getSize();
        tiles = new JButton[size][size];

        JPanel content = new JPanel(new BorderLayout(0, 10));
        content.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        content.add(new JLabel("One Spike per row, column, and region. Spikes cannot touch."),
            BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridLayout(size, size, 3, 3));
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                tiles[row][col] = createTile(game, row, col);
                grid.add(tiles[row][col]);
            }
        }
        content.add(grid, BorderLayout.CENTER);
        content.add(status, BorderLayout.SOUTH);

        setContentPane(content);
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent event) {
                game.endGame();
            }
        });
        pack();
        setLocationRelativeTo(null);
    }

    private JButton createTile(ZagDoku game, int row, int col) {
        Cell cell = board.getCell(row, col);
        JButton button = new JButton();
        button.setPreferredSize(new Dimension(74, 52));
        button.setMargin(new Insets(0, 0, 0, 0));
        button.setBackground(REGION_COLORS[cell.getRegion() - 'A']);
        button.setOpaque(true);
        button.setEnabled(!cell.isLocked());
        button.addActionListener(event -> game.submitMove(row, col));
        return button;
    }

    void refreshTiles() {
        for (int row = 0; row < tiles.length; row++) {
            for (int col = 0; col < tiles[row].length; col++) {
                tiles[row][col].setText(tileText(board.getCell(row, col)));
            }
        }
    }

    void showWin(boolean won) {
        status.setText(won ? "Puzzle solved!" : CONTROLS);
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
}
