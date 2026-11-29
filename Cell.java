public class Cell {
    private char region;
    private boolean hasCat;
    private boolean isLocked;

    public Cell(char region, boolean hasCat, boolean isLocked) {
        this.region = region;
        this.hasCat = hasCat;
        this.isLocked = isLocked;
    }

    public char getRegion() {
        return region;
    }

    public boolean hasCat() {
        return hasCat;
    }

    public boolean setHasCat(boolean hasCat) {
        if (!isLocked) {
            this.hasCat = hasCat;
        }
    }

    public boolean isLocked() {
        return isLocked;
    }

    @Override
    public String toString() {
        return "" + region + (hasCat ? "1" : "0");
    }
}
