import java.awt.*;

public class Enemy {
    protected int x, y, width, height, hp, baseSpeed;
    protected String level;

    public Enemy(int x, int y, String level) {
        this.x = x;
        this.y = y;
        this.level = level;
        switch (level) {
            case "low":
                hp = 1;
                width = height = 30;
                baseSpeed = 4;
                break;
            case "medium":
                hp = 2;
                width = height = 50;
                baseSpeed = 5;
                break;
            case "high":
                hp = 3;
                width = height = 70;
                baseSpeed = 6;
                break;
            default:
                hp = 1;
                width = height = 30;
                baseSpeed = 3;
        }
    }

    public void updateWithMultiplier(double multiplier) {
        y += (int) Math.max(1, Math.round(baseSpeed * multiplier));
    }

    public void update() {
        y += baseSpeed;
    }

    public void draw(Graphics g) {
        Color c = Color.RED;
        if ("low".equals(level)) c = Color.GREEN;
        else if ("medium".equals(level)) c = Color.ORANGE;
        else if ("high".equals(level)) c = Color.RED;

        g.setColor(c);
        g.fillRect(x, y, width, height);

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 16));
        g.drawString(String.valueOf(hp), x + width / 2 - 6, y + height / 2 + 6);
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }

    public void loseHP() { hp = Math.max(0, hp - 1); }
    public int getHP() { return hp; }
    public String getLevel() { return level; }
}
