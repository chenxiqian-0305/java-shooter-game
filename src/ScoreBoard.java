import java.awt.*;

public class ScoreBoard {

    private static int[] globalHighScore = new int[6];  // index 1~5 使用

    public static int getGlobalHighScore(int diff) {
        return globalHighScore[diff];
    }

    public static void updateGlobalHighScore(int diff, int score) {
        if (score > globalHighScore[diff]) {
            globalHighScore[diff] = score;
        }
    }

    private int score = 0;
    private int hp = 5;
    private int highScore = 0;
    private int bombHits = 0;
    private int obstacleHits = 0;
    private int difficulty = 1;
    private int shootCooldown = 0;
    private String hintLine1 = "Shoot: Z (hold for auto)    M: Menu";
    private String hintLine2 = "";
    private final int rightX = 640;
    private final Font normalFont = new Font("Arial", Font.PLAIN, 16);
    private final Font boldFont = new Font("Arial", Font.BOLD, 16);
    private final Font bigFont = new Font("Arial", Font.BOLD, 36);
    private final Font midFont = new Font("Arial", Font.PLAIN, 24);


    private long blockedUntil = 0L;
    private boolean isWinner = false;
    private long playTimeMillis = 0L;

    // ---- getters/setters ----
    public void setBlockedUntil(long t) { blockedUntil = t; }
    public long getBlockedUntil() { return blockedUntil; }
    public void setWinner(boolean w) { isWinner = w; }
    public void setPlayTime(long millis) { playTimeMillis = millis; }

    // ---- 遊戲中畫面 ----
    public void drawInGame(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(normalFont);
        g.drawString("Score: " + score, rightX, 20);
        g.drawString("HP: " + hp, rightX, 40);

        // 這裡顯示「該難度的全局最高分」
        g.drawString("High Score : "
                + getGlobalHighScore(difficulty), rightX, 60);

        g.drawString("Bomb hits: " + bombHits, rightX, 80);
        g.drawString("Obstacle hits: " + obstacleHits, rightX, 100);
        g.drawString("Difficulty: " + difficulty, rightX, 120);

        long totalSeconds = playTimeMillis / 1000;
        long minutes = totalSeconds / 60;
        long seconds = totalSeconds % 60;
        g.drawString(String.format("Time: %02d:%02d", minutes, seconds), 10, 20);

        if (shootCooldown > 0) {
            g.setColor(Color.RED);
            g.setFont(boldFont);
            g.drawString("Cannot shoot: " + shootCooldown + "s", 10, 60);
            g.setColor(Color.BLACK);
            g.setFont(normalFont);
        }

        g.drawString(hintLine1, 10, 40);
        if (!hintLine2.isEmpty()) g.drawString(hintLine2, 10, 56);
    }

    // ---- 結算畫面（贏/輸） ----
    public void drawEndGame(Graphics g, boolean newHighScore) {
        Graphics2D g2 = (Graphics2D) g;
        g2.setColor(new Color(0,0,0,150));
        g2.fillRect(0,0, 8000,8000);

        g.setFont(bigFont);
        if (isWinner) {
            g.setColor(Color.GREEN);
            g.drawString("YOU ARE WINNER :)", 250, 220);
        } else {
            g.setColor(Color.WHITE);
            g.drawString("GAME OVER :(", 250, 220);
        }

        g.setFont(midFont);

        // Final Score
        g.setColor(Color.WHITE);
        g.drawString("Final Score: " + score, 260, 270);

        // High Score（如果刷新，用金色顯示）
        if (newHighScore) {
            g.setColor(new Color(255, 215, 0));
        } else {
            g.setColor(Color.WHITE);
        }

        g.drawString("High Score (Lv." + difficulty + "): "
                + getGlobalHighScore(difficulty), 260, 300);

        // 其他資訊
        g.setColor(Color.WHITE);
        g.drawString("Bomb hits: " + bombHits + "  Obstacle hits: " + obstacleHits, 260, 330);

        long totalSeconds = playTimeMillis / 1000;
        long minutes = totalSeconds / 60;
        long seconds = totalSeconds % 60;
        g.drawString(String.format("Play Time: %02d:%02d", minutes, seconds), 260, 360);

        g.drawString("Press R to Restart", 260, 390);
        g.drawString("Back to Menu: press M", 260, 420);
    }

    // --- 分數 / HP / 命中計數 ---
    public void addScore(int s) {
        score += s;
        if (score > highScore) highScore = score; // 本局內
    }

    public void loseHP() { hp = Math.max(0, hp-1); }
    public void loseHPBy(int v) { hp = Math.max(0,hp-v); }
    public void gainHP(int v) { hp += v; }
    public void addBombHit() { bombHits++; }
    public void addObstacleHit() { obstacleHits++; }

    // --- 其他 getter/setter ---
    public int getScore() { return score; }
    public int getHighScore() { return highScore; }
    public int getShootCooldown() { return shootCooldown; }
    public int getDifficulty() { return difficulty; }

    public void setShootCooldown(int sec) { shootCooldown = Math.max(0, sec); }
    public void setDifficulty(int d) { difficulty = d; }

    // ---- 重置 ----
    public void reset() {
        score = 0;
        hp = 5;
        bombHits = 0;
        obstacleHits = 0;
        shootCooldown = 0;
        difficulty = 1;
        blockedUntil = 0L;
        isWinner = false;
        playTimeMillis = 0L;
    }

    public void setHintLine1(String s) { hintLine1 = s; }
    public void setHintLine2(String s) { hintLine2 = s; }
}
