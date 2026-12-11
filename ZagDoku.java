public class ZagDoku
{
    Level currentLevel;
    Player player;
    Board board;
    private ZagDokuWindow window;
    GameRules game;

    public void submitMove()
    {
        displayBoard();
        if (window != null) {
            if(player.getLives() <= 0) {
            	window.showGameOver();
            	
            }else {
            	window.showWin(checkWin());
            }
        }
    }

    void submitMove(int row, int col, boolean spikeSelected) {

        Cell cell = board.getCell(row, col);

        if (cell == null || cell.isLocked()) {
            return;
        }

        if (spikeSelected) {

            // Don't place another Spike on an existing Spike
            if (cell.hasSpike()) {
                return;
            }

            // Check whether the Spike placement is valid
            if (game.isValidMove(row, col, board)) {
                board.placeObject(row, col, new Spike());
            } else {
                player.addMistake();

                if (window != null) {
                    window.showInvalidMove();
                }
            }

        } else {
            // Allow X to replace an existing Spike or X
            board.placeObject(row, col, new X());
        }

        // Refresh board and check lives/win status
        submitMove();
    }


    public boolean checkWin()
    {
        return board != null && board.isCompleted();
    }

    public void endGame()
    {
        System.exit(0);
    }

    public void displayBoard()
    {
        if (window != null) {
            window.refreshTiles();
        }
    }

    public void startGame()
    {
        // TODO: Ask for the player's name and which level they want to play.
    	player = new Player();
        game = new GameRules();
    	
        board = new Board(Level.firstPuzzle());
        window = new ZagDokuWindow(this, board);
        displayBoard();
        window.setVisible(true);
    }
}
