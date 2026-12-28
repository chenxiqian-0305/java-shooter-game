import java.awt.*;

public class Player {
    private int x, y, width = 50, height = 50;
    private int speed = 10;
    private int hp = 5;
    private boolean left, right, up, down;

    // 新增：紀錄上次撞到障礙物或炸彈的時間
    private long lastHitTime = 0;

    public Player(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void update() {
        if (left && x > 0) x -= speed;
        if (right && x < 750) x += speed;
        if (up && y > 0) y -= speed;
        if (down && y < 550) y += speed;
    }

    public void draw(Graphics g) {
        g.setColor(Color.BLUE);
        g.fillRect(x, y, width, height);

        // draw HP inside player
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 16));
        g.drawString(String.valueOf(hp), x + width / 2 - 6, y + height / 2 + 6);
    }

    public Bullet shoot() {
        return new Bullet(x + width / 2 - 5, y);
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }

    public void moveBy(int dx, int dy) {
        x += dx;
        y += dy;

        // 邊界檢查
        if (x < 0) x = 0;
        if (x > 750) x = 750;
        if (y < 0) y = 0;
        if (y > 550) y = 550;
    }

    // HP 操作
    public int getHP() { return hp; }
    public void loseHP() { hp = Math.max(0, hp - 1); }
    public void loseHPBy(int val) { hp = Math.max(0, hp - val); }
    public void gainHP(int v) { hp += v; }

    // 方向控制
    public void setLeft(boolean v) { left = v; }
    public void setRight(boolean v) { right = v; }
    public void setUp(boolean v) { up = v; }
    public void setDown(boolean v) { down = v; }

    // 新增 getter / setter for lastHitTime
    public long getLastHitTime() { return lastHitTime; }
    public void setLastHitTime(long t) { lastHitTime = t; }
}
