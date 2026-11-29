import java.util.Hashmap;
import java.util.Map;

public class Board {
    //assigned to Darrell Cenido
    //board will contain a matrix of Cells, which is also a class 

    private final Cell[][] grid;
    private final int size;

    // Accepts 2D String array from Level
    public Board(String[][] startData) {
        this.size = startData.length;
        this.grid = new Cell[size][size];
        loadBoard(startData);
    }

    private void loadBoard(String[][] startData) {
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                String token = startData[r][c];
                char region = token.charAt(0);
                boolean hasSpike = (token.charAt(1) == '1');

                Object initialObj = hasSpike ? new Spike() : null;
                grid[r][c] = new Cell(region, initialObj, hasSpike);
            }
        }
    }

    //getCell
    public Cell getCell(int row, int col) {
        if (isValidCoordinaate(row, col)) {
            return grid[row][col];
        }
        return null;
    }

    //placeObject
    public boolean placeObject(int row, int col, Object obj) {
        Cell cell = getCell(row, col);
        if (cell == null) {
            return false;
        }
        return cell.setObject(obj);
    }

    //removeObject
    public boolean removeObject(int row, int col) {
        Cell cell = getCell(row, col);
        if (cell == null) {
            return false;
        }
        return cell.removeObject();
    }

    //isCompleted
    public boolean isCompleted() {
        Map<Character, Integer> regionCounts = new HashMap<>();

        // checks row validity
        for (int r = 0; r < size; r++) {
            int rowSpikeCount = 0;
            for (int c = 0; c < size; c++) {
                Cell current = grid[r][c];
                regionCounts.putIfAbsent(current.getRegion(), 0);

                if (current.hasSpike()) {
                    rowSpikeCount++;
                    regionCounts.put(current.getRegion(), regionCounts.get(current.getRegion()) + 1);

                    if (hasAdjacentSpike(r, c)) {
                        return false;
                    }
                }
            }
            if (rowSpikeCount != 1) {
                return false;
            }
        }

        // checks col validity
        for (int c = 0; c < size; c++) {
            int colSpikeCount = 0;
            for (int r = 0; r < size; r++) {
                if (grid[r][c].hasSpike()) {
                    colSpikeCount++;
                }
            }
            if (colSpikeCount != 1) {
                return false;
            }
        }

        // checks region validity
        for (int count : regionCounts.values()) {
            if (count != 1) {
                return false;
            }
        }

        return true;
    }

    private boolean hasAdjacentSpike(int row, int col) {
        for (int pr = -1; pr <= 1; pr++) {
            for (int pc = -1; pc <= 1; pc++) {
                if (pr == 0 && pc == 0) continue;
                int nr = row + pr;
                int nc = col + pc;
                if (isValidCoordinate(nr, nc) && grid[nr][nc].hasSpike()) {
                    return true;
                }
            }
        }
        return false;
    }

    public int getSize() {
        return size;
    }

    public boolean isValidCoordinate(int row, int col) {
        return row >= 0 && row < size && col >= 0 && col < size;
    }
}