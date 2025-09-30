import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class gameGUI extends JFrame implements ActionListener {
    //Instance variables
    private JPanel topPanel, bottomPanel;
    private JLabel titleLabel, highScoreLabel, timerLabel;
    private JButton instructionBtn, restartBtn, revealBtn;
    private Image wallImage, instructionImage;
    private Game game;
    private JPanel gPanel;
    private Grid grid;

    //Timer variables
    private Timer gameTimer;
    private int secondsElapsed = 0;
    private boolean timerStarted = false;

    //Constructor that creates the game frame and all its parts
    public gameGUI(Game g) {
        this.game = g;
        grid = game.getGrid();

        setTitle("MineWalker");
        setSize(605, 670);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        wallImage  = new ImageIcon(getClass().getResource("/dungeonWall.jpeg")).getImage();
        instructionImage = new ImageIcon(getClass().getResource("/Instructions.png")).getImage();

        // Top Panel
        topPanel = new JPanel(){
            //Draws the brick wall background
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(wallImage, 0, 0,this);
            }
        };

        topPanel.setLayout(new BorderLayout());
        topPanel.setPreferredSize(new Dimension(0, 85));

        titleLabel = new JLabel("MineWalker");
        titleLabel.setForeground(Color.lightGray);
        titleLabel.setFont(new Font("Serif", Font.BOLD, 24));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        timerLabel = new JLabel ("Time: 0s");
        timerLabel.setFont(new Font("Serif", Font.BOLD, 18));
        timerLabel.setForeground(Color.LIGHT_GRAY);
        timerLabel.setHorizontalAlignment(SwingConstants.CENTER);

        highScoreLabel = new JLabel ();
        highScoreLabel.setText("Highscore: " + game.getHighScore() + "s");
        highScoreLabel.setFont(new Font("Serif", Font.BOLD, 18));
        highScoreLabel.setForeground(Color.LIGHT_GRAY);
        highScoreLabel.setHorizontalAlignment(SwingConstants.CENTER);

        topPanel.add(titleLabel, BorderLayout.NORTH);
        topPanel.add(timerLabel, BorderLayout.WEST);
        topPanel.add(highScoreLabel, BorderLayout.EAST);

        //Center panel for the grid
        gPanel = new gridPanel(game, this);

        //Bottom Panel
        bottomPanel = new JPanel(new FlowLayout()){
            @Override
            //draws the brick wall background
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.drawImage(wallImage, 0, 0,this);
        }
        };

        bottomPanel.setPreferredSize(new Dimension(0, 67));

        instructionBtn = new JButton("Instructions");
        restartBtn = new JButton("Restart");
        revealBtn = new JButton("Reveal all");

        bottomPanel.add(restartBtn);
        bottomPanel.add(instructionBtn);
        bottomPanel.add(revealBtn);

        add(topPanel, BorderLayout.NORTH);
        add(gPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        revealBtn.addActionListener(this);
        instructionBtn.addActionListener(this);
        restartBtn.addActionListener(this);

        setUpTimer();
        setVisible(true);
    }

    //Action listener
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == revealBtn) {
            grid.revealAll();
            gPanel.repaint();
            gPanel.requestFocusInWindow();
        }

        //Opens new frame for instructions
        if (e.getSource() == instructionBtn){
            showInstructions();
            revalidate();
            repaint();
        }
        //Restarts game
        if (e.getSource() == restartBtn){
            remove(gPanel);
            game.createGame();

            this.grid = game.getGrid();
            gPanel = new gridPanel(game, this);
            add(gPanel, BorderLayout.CENTER);

            resetTimer();

            revalidate();
            repaint();
            gPanel.requestFocusInWindow();
        }
    }
    //Instruction screen logic
    public void showInstructions(){
        JDialog instructionDialog = new JDialog(this, "Instructions", true);
        instructionDialog.setSize(500, 600);
        instructionDialog.setLocationRelativeTo(this);
        instructionDialog.setLayout(new BorderLayout());

        // Create a custom panel with background image
        JPanel contentPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
                g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);

                g.drawImage(instructionImage, -7, 0, this);
            }
        };
        contentPanel.setLayout(new BorderLayout());

        instructionDialog.setContentPane(contentPanel);
        instructionDialog.setVisible(true);
        gPanel.requestFocusInWindow();
    }

    //Timer logic
    public void setUpTimer(){
        gameTimer = new Timer(1000, e ->{
            secondsElapsed++;
            timerLabel.setText("Time: " + secondsElapsed + "s");
            repaint();
        });
    }
    public void startGameTimer() {
        if (!timerStarted) {
            timerStarted = true;
            gameTimer.start();
        }
    }

    public void stopGameTimer() {
        if (timerStarted) {
            gameTimer.stop();
            timerStarted = false;
            repaint();
        }
    }
    public boolean getTimeStarted(){
        return timerStarted;
    }
    public void resetTimer(){
        secondsElapsed = 0;
        timerLabel.setText("Time: 0s");
        stopGameTimer();
        timerStarted = false;
        repaint();
    }
    public int getSecondsElapsed(){
        return secondsElapsed;
    }
    public void updateHighScoreLabel() {
        highScoreLabel.setText("Highscore: " + game.getHighScore());
    }
}
