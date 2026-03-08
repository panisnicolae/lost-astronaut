package PaooGame.DB;

import PaooGame.Items.Enemy;
import java.util.List;

public class GameState {
    private String mapPath;
    private float heroX;
    private float heroY;
    private int heroHp;
    private int score;
    private long timeElapsed;
    private List<Enemy> enemies;

    public GameState(String mapPath, float heroX, float heroY, int heroHp,
                     int score, long timeElapsed, List<Enemy> enemies) {
        this.mapPath = mapPath;
        this.heroX = heroX;
        this.heroY = heroY;
        this.heroHp = heroHp;
        this.score = score;
        this.timeElapsed = timeElapsed;
        this.enemies = enemies;
    }

    public String getMapPath() { return mapPath; }
    public float getHeroX() { return heroX; }
    public float getHeroY() { return heroY; }
    public int getHeroHp() { return heroHp; }
    public int getScore() { return score; }
    public long getTimeElapsed() { return timeElapsed; }
    public List<Enemy> getEnemies() { return enemies; }
}