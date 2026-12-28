import javax.swing.*;
import java.awt.*;

public class MenuPanel extends JPanel {
    private static final long serialVersionUID = 1L;
    private final JFrame parent;

    public MenuPanel(JFrame parent) {
        this.parent = parent;

        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        JLabel title = new JLabel("Shooting Game", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 40));
        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        add(title, BorderLayout.NORTH);

        JPanel center = new JPanel();
        center.setBackground(Color.WHITE);
        center.setLayout(new GridLayout(3, 1, 20, 20));
        center.setBorder(BorderFactory.createEmptyBorder(50, 200, 50, 200));
        add(center, BorderLayout.CENTER);

        JButton easyBtn = new JButton("Simple");
        easyBtn.setFont(new Font("Arial", Font.BOLD, 24));
        easyBtn.setBackground(new Color(144, 238, 144));
        easyBtn.setFocusPainted(false);
        center.add(easyBtn);

        JButton mediumBtn = new JButton("Medium");
        mediumBtn.setFont(new Font("Arial", Font.BOLD, 24));
        mediumBtn.setBackground(new Color(255, 215, 0));
        mediumBtn.setFocusPainted(false);
        center.add(mediumBtn);

        JButton hardBtn = new JButton("Hard");
        hardBtn.setFont(new Font("Arial", Font.BOLD, 24));
        hardBtn.setBackground(new Color(255, 99, 71));
        hardBtn.setFocusPainted(false);
        center.add(hardBtn);

        JLabel hint = new JLabel("Controls: Arrow keys-move, Z-shoot, R-restart, M-menu", SwingConstants.CENTER);
        hint.setFont(new Font("Arial", Font.PLAIN, 16));
        hint.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        add(hint, BorderLayout.SOUTH);

        easyBtn.addActionListener(e -> startGame(1));
        mediumBtn.addActionListener(e -> startGame(2));
        hardBtn.addActionListener(e -> startGame(3));
    }

    private void startGame(int difficulty) {
        GamePanel game = new GamePanel(difficulty);
        parent.setContentPane(game);
        parent.revalidate();
        game.requestFocusInWindow();
        game.startGame();
    }
}
