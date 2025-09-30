public class Cell {
    //Instance variables
    private boolean hasMine;
    private boolean isRevealed;
    private int adjacentMines;
    private boolean isFlagged;

    //Constructor
    public Cell() {
        hasMine = false;
        isRevealed = false;
        adjacentMines = 0;
        isFlagged = false;
    }

    //Getter Methods
    public boolean getHasMine() {
        return this.hasMine;
    }
    public boolean getIsRevealed() {
        return isRevealed;
    }

    public int getAdjacentMines() {
        return this.adjacentMines;
    }
    public boolean getIsFlag(){
        return this.isFlagged;
    }

    //Setter methods
    public void setHasMine(boolean hasMine) {
        this.hasMine = hasMine;
    }

    public void setAdjacentMines(int count) {
        adjacentMines = count;
    }
    public void reveal() {
        if (!isFlagged){
            isRevealed = true;
        }
    }
    public void setIsFlagged(boolean b){
        isFlagged = b;
    }
    public void toggleFlag() {
        isFlagged = !isFlagged;
    }

    public String toString() {
        return "Mine: " + hasMine + ", Revealed: " + isRevealed + ", Adjacent: " + adjacentMines;
    }
}