public class Cell {
    private final char region;
    private final boolean isLocked;
    private Object occupant; // Holds Spike, X, CrossOut, or null

    public Cell(char region, Object occupant, boolean isLocked) {
        this.region = region;
        this.occupant = occupant;
        this.isLocked = isLocked;
    }

    public char getRegion() {
        return region;
    }

    public boolean isLocked() {
        return isLocked;
    }

    public Object getObject() {
        return occupant;
    }

    public boolean isEmpty() {
        return occupant == null; 
    }

    // Helper for GameRules: checks if this cell specifically holds a Spike (and not an X)
    public boolean hasSpike() {
        return occupant instanceof Spike;
    }

    // Preserves starting clues
    public boolean setObject(Object occupant) {
        if (isLocked) {
            return false;
        }
        this.occupant = occupant;
        return true;
    }

    public boolean removeObject() {
        return setObject(null);
    }

    @Override
    public String toString() {
        String status = hasSpike() ? "1" : (occupant != null ? "X" : "0"); 
        return "" + region + status;
    }
}