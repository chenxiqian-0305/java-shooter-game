import java.awt.*;

public class HeartItem {
    private int x, y;
    private int size = 24;
    private int speed = 3;

    public HeartItem(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void update() {
        y += speed;
    }

    public void draw(Graphics g) {
        g.setColor(Color.PINK);
        int[] xs = { x + size/2, x, x + size };
        int[] ys = { y, y + size, y + size };
        g.fillPolygon(xs, ys, 3);

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 12));
        g.drawString("+1", x + 6, y + size - 6);
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, size, size);
    }

    public int getY() { return y; }
}
