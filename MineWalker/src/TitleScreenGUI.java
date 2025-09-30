import javax.swing.*;
import java.awt.*;

public class TitleScreenGUI extends JFrame {
    private Image background, instructionImage;

    public TitleScreenGUI() {
        setTitle("MineWalker");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        instructionImage = new ImageIcon(getClass().getResource("/Instructions.png")).getImage();
        background = new ImageIcon(getClass().getResource("/titlesxcreen.png")).getImage();

        // Custom panel to draw background and hold buttons
        JPanel content = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(background, 0, 0, getWidth(), getHeight(), this);
            }
        };

        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));

        content.add(Box.createVerticalGlue());
        content.add(Box.createVerticalGlue());
        content.add(Box.createVerticalGlue());

        // Start button
        JButton startButton = new JButton("Start");
        startButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        startButton.setPreferredSize(new Dimension(200, 40));
        startButton.setMaximumSize(new Dimension(200, 40));
        content.add(startButton);

        content.add(Box.createRigidArea(new Dimension(0, 20)));

        // Instructions button
        JButton instructionsButton = new JButton("Instructions");
        instructionsButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        instructionsButton.setPreferredSize(new Dimension(200, 40));
        instructionsButton.setMaximumSize(new Dimension(200, 40));
        content.add(instructionsButton);

        content.add(Box.createVerticalGlue());

        setContentPane(content);
        setVisible(true);

        // Button actions
        startButton.addActionListener(e -> {
            dispose();
            new gameGUI(new Game()); // Lunches the game
        });

        instructionsButton.addActionListener(e -> {
                JDialog instructionDialog = new JDialog(this, "Instructions", true);
                instructionDialog.setSize(500, 600);
                instructionDialog.setLocationRelativeTo(this);
                instructionDialog.setLayout(new BorderLayout());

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
        });
    }
}