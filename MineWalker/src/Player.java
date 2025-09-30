public class Player {
    //Instance variables
    private int playerRow;
    private int playerCol;

    //Creats player and sets location
    public Player(int row, int col){
        this.playerRow = row;
        this.playerCol = col;
    }

    public int getPlayerRow(){
        return playerRow;
    }
    public int getPlayerCol(){
        return playerCol;
    }

    public void changePlayerRow(int num){
        playerRow += num;
    }
    public void changePlayerCol(int num){
        playerCol += num;
    }
    //Changes location on the array to move
    public void setPosition(int row, int col){
        playerRow = row;
        playerCol = col;
    }
}
