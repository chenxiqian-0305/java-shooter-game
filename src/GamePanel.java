import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Iterator;

public class GamePanel extends JPanel implements ActionListener, KeyListener {
    private static final long serialVersionUID = 1L;

    private Player player;
    private ArrayList<Enemy> enemies;
    private ArrayList<Bullet> bullets;
    private ArrayList<HeartItem> items;
    private ArrayList<Obstacle> obstacles;
    private Timer gameTimer;
    private ScoreBoard scoreBoard;
    private boolean isGameOver = false;
    private boolean shooting = false;
    private int shootCooldown = 0;
    private boolean newHighScore = false;
    private int difficultyLevel = 1;
    private double difficultyMultiplier = 1.0;
    private double baseSpawnRate = 0.02;
    private long gameStartTime = 0L;

    public GamePanel(int difficulty) {
        this.difficultyLevel = Math.max(1, Math.min(5, difficulty));
        this.difficultyMultiplier = 1.0 + difficultyLevel * 0.2;
        setFocusable(true);
        addKeyListener(this);

        player = new Player(375, 500);
        enemies = new ArrayList<>();
        bullets = new ArrayList<>();
        items = new ArrayList<>();
        obstacles = new ArrayList<>();

        scoreBoard = new ScoreBoard();
        scoreBoard.setDifficulty(difficultyLevel);

        gameTimer = new Timer(20, this);
    }

    @Override
    public void addNotify() {
        super.addNotify();
        requestFocusInWindow();
    }

    public void startGame() {
        gameStartTime = System.currentTimeMillis();
        gameTimer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(new Color(220, 240, 255));
        g.fillRect(0, 0, getWidth(), getHeight());

        player.draw(g);
        for (Enemy e : enemies) e.draw(g);
        for (Bullet b : bullets) b.draw(g);
        for (HeartItem it : items) it.draw(g);
        for (Obstacle ob : obstacles) ob.draw(g);

        scoreBoard.drawInGame(g);

        if (isGameOver) {
            scoreBoard.drawEndGame(g, newHighScore);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!isGameOver) {
            player.update();

            long now = System.currentTimeMillis();
            scoreBoard.setPlayTime(now - gameStartTime);

            Iterator<Bullet> bit = bullets.iterator();
            while (bit.hasNext()) {
                Bullet b = bit.next();
                b.update();
                if (b.getY() < -30) bit.remove();
            }

            for (Enemy en : enemies) en.updateWithMultiplier(difficultyMultiplier);

            Iterator<HeartItem> it = items.iterator();
            while (it.hasNext()) {
                HeartItem hi = it.next();
                hi.update();
                if (hi.getY() > getHeight() + 30) it.remove();
            }

            Iterator<Obstacle> obIt = obstacles.iterator();
            while (obIt.hasNext()) {
                Obstacle ob = obIt.next();
                ob.update();
                if (ob.getBounds().y > getHeight() + 30) obIt.remove();
            }

            spawnThings();
            checkCollisions();

            int remaining = (int)((scoreBoard.getBlockedUntil() - now) / 1000L);
            scoreBoard.setShootCooldown(Math.max(0, remaining));
            boolean blockedFromShooting = scoreBoard.getShootCooldown() > 0;

            if (shooting && !blockedFromShooting) {
                shootCooldown++;
                if (shootCooldown >= 8) {
                    bullets.add(player.shoot());
                    shootCooldown = 0;
                }
            }

            if (scoreBoard.getScore() >= 1000) {
                scoreBoard.setWinner(true);
                endGame();
            }

            if (player.getHP() <= 0) {
                scoreBoard.setWinner(false);
                endGame();
            }
        }
        repaint();
    }

    private void spawnThings() {
        double spawnChance = baseSpawnRate * difficultyMultiplier;
        if (Math.random() < spawnChance) {
            int x = (int) (Math.random() * (getWidth() - 80));
            double r = Math.random();
            if (r < 0.12) enemies.add(new BombEnemy(x, -60));
            else {
                double rr = Math.random();
                if (rr < 0.5) enemies.add(new Enemy(x, -50, "low"));
                else if (rr < 0.85) enemies.add(new Enemy(x, -50, "medium"));
                else enemies.add(new Enemy(x, -50, "high"));
            }
        }

        double heartChance = 0.005;
        if (Math.random() < heartChance) {
            int x = (int) (Math.random() * (getWidth() - 40));
            items.add(new HeartItem(x, -30));
        }

        double obsChance = 0.005 * difficultyMultiplier;
        if (Math.random() < obsChance) {
            int w = 50 + (int)(Math.random() * 50 * difficultyMultiplier);
            int h = 20 + (int)(Math.random() * 30 * difficultyMultiplier);
            int x = (int)(Math.random() * (getWidth() - w));
            int speed = 2 + (int)(Math.random() * difficultyMultiplier * 2);
            obstacles.add(new Obstacle(x, -h, w, h, speed));
        }
    }

    private void checkCollisions() {
        Iterator<Bullet> bit = bullets.iterator();
        while (bit.hasNext()) {
            Bullet b = bit.next();
            Iterator<Enemy> eit = enemies.iterator();
            while (eit.hasNext()) {
                Enemy en = eit.next();
                if (b.getBounds().intersects(en.getBounds())) {
                    if (en instanceof BombEnemy) {
                        player.loseHPBy(5);
                        scoreBoard.loseHPBy(5);
                        scoreBoard.addBombHit();
                        eit.remove();
                    } else {
                        bit.remove();
                        en.loseHP();
                        if (en.getHP() <= 0) {
                            int pts = "low".equals(en.getLevel()) ? 10 : "medium".equals(en.getLevel()) ? 20 : 30;
                            eit.remove();
                            scoreBoard.addScore(pts);
                        }
                    }
                    break;
                }
            }
        }

        Iterator<Enemy> eit2 = enemies.iterator();
        while (eit2.hasNext()) {
            Enemy en = eit2.next();
            if (en.getBounds().intersects(player.getBounds())) {
                eit2.remove();
                if (en instanceof BombEnemy) {
                    player.loseHPBy(5);
                    scoreBoard.loseHPBy(5);
                    scoreBoard.addBombHit();
                } else {
                    player.loseHP();
                    scoreBoard.loseHP();
                }
            }
        }

        Iterator<Obstacle> obIt = obstacles.iterator();
        while (obIt.hasNext()) {
            Obstacle ob = obIt.next();
            if (ob.getBounds().intersects(player.getBounds())) {
                obIt.remove();
                scoreBoard.addObstacleHit();
                long currentBlocked = scoreBoard.getBlockedUntil();
                long now = System.currentTimeMillis();
                long newBlocked = Math.max(currentBlocked, now) + 5000;
                scoreBoard.setBlockedUntil(newBlocked);
            }
        }

        Iterator<HeartItem> hit = items.iterator();
        while (hit.hasNext()) {
            HeartItem hi = hit.next();
            if (hi.getBounds().intersects(player.getBounds())) {
                hit.remove();
                player.gainHP(1);
                scoreBoard.gainHP(1);
            }
        }
    }

    private void endGame() {
        isGameOver = true;
        gameTimer.stop();

        int diff = difficultyLevel;
        int finalScore = scoreBoard.getScore();

        int oldHigh = ScoreBoard.getGlobalHighScore(diff);

        if (finalScore > oldHigh) {
            newHighScore = true;
            ScoreBoard.updateGlobalHighScore(diff, finalScore);
        } else {
            newHighScore = false;
        }
    }

    private void returnToMenu() {
        gameTimer.stop();
        JFrame top = (JFrame) SwingUtilities.getWindowAncestor(this);
        top.setContentPane(new MenuPanel(top));
        top.revalidate();
    }

    private void restartGame() {
        player = new Player(375, 500);
        enemies.clear();
        bullets.clear();
        items.clear();
        obstacles.clear();
        scoreBoard.reset();
        scoreBoard.setDifficulty(difficultyLevel);
        isGameOver = false;
        newHighScore = false;
        shootCooldown = 0;
        gameStartTime = System.currentTimeMillis();
        requestFocusInWindow();
        gameTimer.start();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int k = e.getKeyCode();
        if (!isGameOver) {
            if (k == KeyEvent.VK_LEFT) player.setLeft(true);
            if (k == KeyEvent.VK_RIGHT) player.setRight(true);
            if (k == KeyEvent.VK_UP) player.setUp(true);
            if (k == KeyEvent.VK_DOWN) player.setDown(true);
            if (k == KeyEvent.VK_Z) {
                shooting = true;
                shootCooldown = 8;
            }
            if (k == KeyEvent.VK_M) returnToMenu();
        } else {
            if (k == KeyEvent.VK_R) restartGame();
            if (k == KeyEvent.VK_M) returnToMenu();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int k = e.getKeyCode();
        if (k == KeyEvent.VK_LEFT) player.setLeft(false);
        if (k == KeyEvent.VK_RIGHT) player.setRight(false);
        if (k == KeyEvent.VK_UP) player.setUp(false);
        if (k == KeyEvent.VK_DOWN) player.setDown(false);
        if (k == KeyEvent.VK_Z) shooting = false;
    }

    @Override
    public void keyTyped(KeyEvent e) {}
}
