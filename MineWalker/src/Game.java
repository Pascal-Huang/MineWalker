import java.io.*;

public class Game {
    private Grid grid;
    private Player player;
    private int startRow = 6;
    private int startCol = 0;
    private int endCol = 15;
    private int highScore = 1000000;

    public Game(){
        //Creating the grid
        createGame();
        loadHighScore();
    }
    //Creates/initializes the game
    public void createGame(){
        grid = new Grid(13,16);
        player = new Player(startRow, startCol);
        grid.generateMines(startRow, startCol, endCol);
        grid.calculateAllAdjacentMines();
        grid.gridToString();
    }

    //Highscore logic with file i/o
    public void loadHighScore() {
        try {
            File file = new File("highscore.txt");
            if (file.exists()) {
                BufferedReader br = new BufferedReader(new FileReader(file));
                String line = br.readLine();
                highScore = Integer.parseInt(line);
                br.close();
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading high score.");
        }
    }

    //When the time is shorter than previous highscore, calls this method
    public void setHighscore(int newTime) {
        try {
            PrintWriter pw = new PrintWriter(new FileWriter("highscore.txt"));
            pw.println(newTime);
            pw.close();
            highScore = newTime;
        } catch (IOException e) {
            System.out.println("Error saving high score");
        }
    }

    //Getter methods
    public Grid getGrid(){
        return grid;
    }
    public Player getPlayer(){
        return player;
    }

    public int getStartRow(){
        return startRow;
    }
    public int getStartCol(){
        return startCol;
    }
    public int getEndCol(){
        return endCol;
    }
    public int getHighScore(){ return highScore; }






}
