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
            window.showWin(checkWin());
        }
    }

    void submitMove(int row, int col)
    {
        Cell cell = board.getCell(row, col);
        if (cell == null || cell.isLocked()) {
            return;
        }

        // TODO: Use GameRules to validate moves once its checks are implemented.
        if (cell.isEmpty()) {
            //checks if valid move due to game rules
            if(game.isValidMove(row, col, board))
            {
                board.placeObject(row, col, new Spike());
            }
            else{
                board.placeObject(row, col, new CrossOut());
            }
        } else if (cell.hasSpike()) {
            board.placeObject(row, col, new X());
        } else {
            board.removeObject(row, col);
        }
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
