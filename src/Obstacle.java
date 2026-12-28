import java.awt.*;

public class Obstacle {
    private int x, y, width, height;
    private int speed;
    private Rectangle rect;

    private boolean counted = false;

    public Obstacle(int x, int y, int width, int height, int speed) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.speed = speed;
        rect = new Rectangle(x, y, width, height);
    }

    public void draw(Graphics g) {
        g.setColor(Color.GRAY);
        g.fillRect(x, y, width, height);
    }

    public void update() {
        y += speed;
        rect.setLocation(x, y);
    }

    public Rectangle getBounds() {
        return rect;
    }

    public boolean isCounted() { return counted; }
    public void setCounted(boolean c) { counted = c; }
}
