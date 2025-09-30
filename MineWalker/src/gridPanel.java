import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class gridPanel extends JPanel implements KeyListener {
    //Instance variables
    private Game game;
    private gameGUI gameGui;
    private Grid grid;
    private Player player;
    private Cell target;
    private Image flagImage, playerImage, portalImage;
    //Set tilesize for gui
    private int tileSize = 37;

    //Trophy image
    ImageIcon trophyImage = new ImageIcon(getClass().getResource("/Pixel trophy.png"));

    //Turns the 2D array of cells into a visual grid + player + flags + end portal
    public gridPanel(Game g, gameGUI gui) {
        this.game = g;
        this.gameGui = gui;
        this.grid = game.getGrid();
        this.player = game.getPlayer();

        setPreferredSize(new Dimension(grid.getCols() * tileSize, grid.getRows() * tileSize));
        setFocusable(true);
        addKeyListener(this);
        requestFocusInWindow();

        flagImage = new ImageIcon(getClass().getResource("/redFlag.png")).getImage();
        playerImage = new ImageIcon(getClass().getResource("/knight.png")).getImage();
        portalImage = new ImageIcon(getClass().getResource("/portal exit.png")).getImage();
        ImageIcon trophyImage = new ImageIcon(getClass().getResource("/Pixel trophy.png"));


        //Flag clicking logic
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                super.mouseClicked(e);

                if (SwingUtilities.isRightMouseButton(e)){
                    int col = e.getX() / tileSize;
                    int row = e.getY() / tileSize;

                    if (grid.isInBounds(row, col)){
                        Cell cell = grid.getCell(row, col);

                        if (!cell.getIsRevealed()){
                            cell.toggleFlag();
                            repaint();
                        }
                    }
                }
            }
        });
    }

    //Draws the grid with paintComponent
    @Override
    public void paint(Graphics g) {
        super.paint(g);

        for (int r = 0; r < grid.getRows(); r++) {
            for (int c = 0; c < grid.getCols(); c++) {
                Cell cell = grid.getCell(r, c);

                int x = c * tileSize;
                int y = r * tileSize;

                if (cell.getIsRevealed()) {
                    //Alternating pattern
                    if ((r + c) % 2 ==0){
                        g.setColor(new Color(169, 178, 162));
                    }
                    else{
                        g.setColor(new Color(214, 218, 211));
                    }
                }
                else {
                    if ((c + r) % 2 == 0) {
                        //Alternating pattern when not revealed
                        g.setColor(new Color(87, 99, 105));
                    } else {
                        g.setColor(new Color(120, 138, 135));
                    }
                }
                g.fillRect(x,y,tileSize,tileSize);

                g.setColor(new Color(46, 34, 47));
                g.drawRect(x, y, tileSize, tileSize);

                if (cell.getIsRevealed() && !cell.getHasMine()) {
                    if (cell.getAdjacentMines() > 0) {
                        g.drawString("" + cell.getAdjacentMines(), x + tileSize / 2 - 4, y + tileSize / 2 + 4);
                    }
                }
                if (cell.getIsRevealed() && cell.getHasMine()) {
                    g.setColor(Color.red);
                    g.fillRect(x + 5, y + 5, tileSize - 10, tileSize - 10);
                }
                if (r == game.getStartRow() && c == game.getEndCol()){
                    g.drawImage(portalImage, x + 5, y + 5, tileSize - 10, tileSize - 10, this);

                }
                //If it detects a file on a cell, draws a flag over the tile
                if (!cell.getIsRevealed() && cell.getIsFlag()) {
                    g.drawImage(flagImage, x + 5, y + 5, tileSize - 10, tileSize - 10, this);
                }
                // If it detects the player on a cell, it will draw the player on the tile
                if (r == player.getPlayerRow() && c == player.getPlayerCol()){
                    g.drawImage(playerImage, x + 5, y + 5, tileSize - 10, tileSize - 10, this);
                }
            }
        }
    }

    //Player Movement
    @Override
    public void keyPressed(KeyEvent e) {
        int keyPressed = e.getKeyCode();
        int newRow = player.getPlayerRow();
        int newCol = player.getPlayerCol();

        switch (keyPressed) {
            case KeyEvent.VK_W:
                newRow--;
                break;
            case KeyEvent.VK_S:
                newRow++;
                break;
            case KeyEvent.VK_A:
                newCol--;
                break;
            case KeyEvent.VK_D:
                newCol++;
                break;
        }
        if (!grid.isInBounds(newRow, newCol)) return;

        target = grid.getCell(newRow, newCol);
        if (target.getIsFlag()) return;

        player.setPosition(newRow, newCol);
        if (player.getPlayerRow() == game.getStartRow() && player.getPlayerCol() == game.getEndCol()) {
            repaint();
            gameGui.stopGameTimer();
            winScreen();
        }

        if (!gameGui.getTimeStarted()) {
            gameGui.startGameTimer();
        }

        if (!target.getIsRevealed()) {
            if (target.getHasMine()) {
                grid.revealAll();
                gameGui.stopGameTimer();
                repaint();
                loseScreen();
            } else if (target.getAdjacentMines() == 0) {
                grid.recursiveReveal(player.getPlayerRow(), player.getPlayerCol());
            }
            else{
            }
            target.reveal();
        }
        repaint();
    }
    //Pop up to show you have won with restart/exit button
    public void winScreen(){
        int time = gameGui.getSecondsElapsed();
        if (time < game.getHighScore()) {
            game.setHighscore(time);
            gameGui.updateHighScoreLabel();
            JOptionPane.showMessageDialog(this,
                    "New High Score! " + time + "s",
                    "New Record", JOptionPane.INFORMATION_MESSAGE);

        }

        int option = JOptionPane.showOptionDialog(
                this,
                "You Win!!!  Time: " + gameGui.getSecondsElapsed() + "s" + "\nWhat would you like to do?",
                "Victory!",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                trophyImage,
                new Object[]{"Restart", "Exit"},
                "Restart"
        );
        if (option == JOptionPane.YES_OPTION) {
            game.createGame();
            this.grid = game.getGrid();
            this.player = game.getPlayer();
            gameGui.resetTimer();
            requestFocusInWindow();
        } else {
            System.exit(0); // Exit game
        }
    }
    //Pop up for losing with restart/exit button
    public void loseScreen(){
        int option = JOptionPane.showOptionDialog(
                this,
                "Boom!!!\nYou hit a mine :(",
                "Game Over!",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.ERROR_MESSAGE,
                null,
                new Object[]{"Restart", "Exit"},
                "Restart"
        );
        if (option == JOptionPane.YES_OPTION) {
            game.createGame();
            this.grid = game.getGrid();
            this.player = game.getPlayer();
            repaint();
            gameGui.resetTimer();
            requestFocusInWindow();
        } else {
            System.exit(0); // Exit game
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {}
    @Override
    public void keyReleased(KeyEvent e) {}
}
