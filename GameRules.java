public class GameRules 
{
    public boolean isValidMove(int row, int col, Board board)
    {
        Cell myCell = board.getCell(row, col);
        int validCount = 0;
        //check valid move based on what move is
        //check row and check col
        return checkRow(row, col, board)
        && checkCol(row, col, board)
        && checkRegional(row, col, board, myCell)
        && checkAdjacentandDiagonal(row, col, board);
    }

    public boolean checkRow(int row, int col, Board board)
    {
        boolean validity = true;
        int size = board.getSize(); //number of rows and cols because of the square nature 
        for (int i = 0; i < size; i ++)
        {
            Cell cell = board.getCell(row, i);
            if (cell.hasSpike())
            {
                return false;
            }
            else{
                validity = true;
            }
        }

        return validity;
    }

    public boolean checkCol(int row, int col, Board board)
    {
        boolean validity = true;
        int size = board.getSize(); //number of rows and cols because of the square nature 
        for (int i = 0; i < size; i ++)
        {
            Cell cell = board.getCell(i, col);
            if (cell.hasSpike())
            {
                return false;
            }
            else{
                validity = true;
            }
        }

        return validity;
    }

    public boolean checkRegional(int row, int col, Board board, Cell myCell)
    {
        char region = myCell.getRegion();
        int size = board.getSize();
        boolean validity = true;
        for (int i = 0; i < size; i ++)
        {
            for (int j = 0; j < size; j ++)
            {
                Cell cell = board.getCell(i, j);
                if (i == row && j == col)
                {
                    continue;
                }
                if (cell.getRegion() == region && cell.hasSpike()){
                    return false;
                }
            }
        }
        return validity;
    }

    public boolean checkAdjacentandDiagonal(int row, int col, Board board)
    {
        boolean validity = true;
        if (board.hasAdjacentSpike(row, col))
        {
            return false;
        }
        //now check Diagonal
        //need to check: [row - 1][col - 1], [row + 1][col + 1], [row + 1][col - 1], [row - 1][col + 1]
        Cell topL = board.getCell(row - 1, col - 1);
        Cell topR = board.getCell(row - 1, col + 1);
        Cell bottomL = board.getCell(row + 1, col - 1);
        Cell bottomR = board.getCell(row + 1, col + 1);
        if (topL != null)
        {
            if (topL.hasSpike())
            {
                return false;
            }
        }
        if (topR != null)
        {
            if (topR.hasSpike())
            {
                return false;
            }
        }
        if (bottomL != null)
        {
            if (bottomL.hasSpike())
            {
                return false;
            }
        }
        if (bottomR != null)
        {
            if (bottomR.hasSpike())
            {
                return false;
            }
        }
        

        return true;
    }


}