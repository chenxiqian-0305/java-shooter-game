import java.awt.*;

public class BombEnemy extends Enemy {

    private boolean counted = false;

    public BombEnemy(int x, int y) {
        super(x, y, "bomb");
        this.hp = 1;
        this.width = 40;
        this.height = 40;
        this.baseSpeed = 3;
    }

    @Override
    public void draw(Graphics g) {
        g.setColor(Color.DARK_GRAY);
        g.fillOval(x, y, width, height);

        g.setColor(Color.RED);
        g.drawLine(x + 8, y + 8, x + width - 8, y + height - 8);
        g.drawLine(x + 8, y + height - 8, x + width - 8, y + 8);

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 12));
        g.drawString("B", x + width / 2 - 4, y + height / 2 + 5);
    }

    @Override
    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }

    public boolean isCounted() { return counted; }
    public void setCounted(boolean c) { counted = c; }
}
