public class Grid {
    //Instance variables
    private int rows;
    private int cols;
    private Cell[][] grid;

    // Grid constructor
    public Grid(int r, int c) {
        this.rows = r;
        this.cols = c;

        grid = new Cell[r][c];

        // Initializing 2d Array
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                grid[i][j] = new Cell();
            }
        }
    }

    // Getter methods
    public int getRows(){
        return this.rows;
    }
    public int getCols(){
        return this.cols;
    }
    public Cell getCell(int rows, int cols){
        return grid[rows][cols];
    }

    // Generates mines, making sure starting and ending tiles is safe
    public void generateMines(int startRow, int startCol, int endCol){
        for (int r = 0; r < this.getRows(); r++){
            for (int c = 0; c < this.getCols(); c++){
                if (Math.abs(r - startRow) <= 1 && Math.abs(c - startCol) <= 1) continue;
                if (r == startRow && c == endCol) continue;
                if (Math.random() <= .18) {
                    grid[r][c].setHasMine(true);
                }
            }
        }
    }
    // Returns number of adjacent mines around tile (row, col)
    public int calculateAdjacentMines(int row, int col){
        int count = 0;
        for (int r = -1; r <= 1; r++){
            for (int c = -1; c <= 1; c++){
                if  (r == 0 && c == 0) continue;

                int adjacentRow = row + r;
                int adjacentCol = col + c;

                if (isInBounds(adjacentRow, adjacentCol) && grid[adjacentRow][adjacentCol].getHasMine()){
                    count++;
                }
            }
        }
        return count;
    }
    //When checking adjacent mines, makes sures the value is not out of bounds
    public boolean isInBounds(int row, int col) {
        return row >= 0 && row < rows && col >= 0 && col < cols;
    }

    //Uses calculateAdjacentMines and determines the count for all tiles
    public void calculateAllAdjacentMines(){
        for (int r = 0; r < this.getRows(); r++){
            for (int c = 0; c < this.getCols(); c++){
                if (!grid[r][c].getHasMine()){
                    int count = calculateAdjacentMines(r, c);
                    grid[r][c].setAdjacentMines(count);
                }
            }
        }
    }
    //For testing purposes to reveal everything
    public void revealAll() {
        for (int r = 0; r < this.getRows(); r++) {
            for (int c = 0; c < this.getCols(); c++) {
                grid[r][c].reveal();
            }
        }
    }

    //When a tile with an adjacent mine count of 0 is revealed, checks/reveals all surrounding tiles with 0 too
    public void recursiveReveal(int row, int col) {
        if (!isInBounds(row, col)) return;

        Cell current = grid[row][col];
        if(current.getIsRevealed()) return;
        if (current.getHasMine()) return;
        current.reveal();
        if (current.getAdjacentMines() > 0) return;
        for (int r = -1; r <= 1; r++){
            for (int c = -1; c <= 1; c++){
                if (r == 0 && c == 0) continue;
                recursiveReveal(row + r, col + c);
            }
        }
    }

    //Prints out a visual grid to console
    public void gridToString(){
        for (int i = 0; i < this.getRows(); i ++){
            for (int j = 0; j < this.getCols(); j++){
                if (grid[i][j].getIsRevealed()) {
                    System.out.print("[R], ");
                } else if (grid[i][j].getHasMine()) {
                    System.out.print("[*], ");
                } else {
                    System.out.print("[" + grid[i][j].getAdjacentMines() + "], ");
                }
            }
            System.out.println();
        }
    }
}