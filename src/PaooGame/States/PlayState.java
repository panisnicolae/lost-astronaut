package PaooGame.States;

import PaooGame.DB.GameState;
import PaooGame.DB.HighScore;
import PaooGame.GameManagment.GameOver;
import PaooGame.GameManagment.GameScore;
import PaooGame.GameManagment.GameTimer;
import PaooGame.Input.*;
import PaooGame.Items.*;
import PaooGame.Maps.*;
import PaooGame.RefLinks;
import PaooGame.Tiles.Tile;

import java.awt.*;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import static PaooGame.Items.EnemyFactory.*;


public class PlayState extends State {
    private Map map;
    private Hero hero;
    private List<Enemy> enemies;
    private String currentLevel;
    private GameTimer gameTimer;
    private GameScore gameScore;
    private GameOver gameOver;
    private boolean isDead = false;
    private long deathTime;
    private final long DEATH_DELAY = 5000;
    private HighScore highScore;

    private boolean levelCompleted;
    private boolean bossTilesChanged = false;

    public PlayState(RefLinks refLink) {
        super(refLink);
        gameTimer = new GameTimer();
        gameScore = new GameScore();
        enemies = new ArrayList<>();
        map = new Map(refLink);
        gameOver = new GameOver(gameScore, gameTimer, currentLevel);
        refLink.SetMap(map);
        highScore = new HighScore();

        hero = new Hero(refLink, 100, 100);
        refLink.SetHero(hero);

        currentLevel = "Easy";
        SetMap("/maps/padure.txt");
        StartLevelTimer();
    }

    //verifica completarea nivelului
    private boolean CheckLevelCompletion() {
        Rectangle heroBounds = hero.getBounds();
        int tileX;
        int tileY;
        switch(currentLevel) {
            case "Easy":
                tileX = 56;
                tileY = 28;
                Rectangle level1Target = new Rectangle(tileX * Tile.TILE_WIDTH, tileY * Tile.TILE_HEIGHT, Tile.TILE_WIDTH, Tile.TILE_HEIGHT);
                return level1Target.intersects(heroBounds);

            case "Medium":
                tileX = 119;
                tileY = 71;
                Rectangle level2Target = new Rectangle(tileX * Tile.TILE_WIDTH, tileY * Tile.TILE_HEIGHT, Tile.TILE_WIDTH, Tile.TILE_HEIGHT);
                return level2Target.intersects(heroBounds);

            case "Hard":
                tileX = 83;
                tileY = 4;
                Rectangle level3Target = new Rectangle(tileX * Tile.TILE_WIDTH, tileY * Tile.TILE_HEIGHT, Tile.TILE_WIDTH, Tile.TILE_HEIGHT);
                return level3Target.intersects(heroBounds);

            default:
                return false;
        }
    }

    public void AddScore(String enemyType) {
        gameScore.addScore(enemyType);
    }

    public void StartLevelTimer() {
        gameTimer.start();
    }

    public void StopLevelTimer() {
        gameTimer.stop();
    }


    public void loadFromSave(GameState savedState) {
        ResetLevel();

        SetMap(savedState.getMapPath());

        hero.SetX(savedState.getHeroX());
        hero.SetY(savedState.getHeroY());
        hero.setCurrentHealth(savedState.getHeroHp());
        gameScore.setScore(savedState.getScore());
        gameTimer.setTime(savedState.getTimeElapsed());
        enemies.clear();
        enemies.addAll(savedState.getEnemies());
        refLink.GetGame().GetCamera().centerOnHero(hero);

        isDead = false;
        levelCompleted = false;
    }

    private void addEnemiesForLevel(String level)
    {
        enemies.clear();
        switch (level)
        {
            case "Easy":
                enemies.add(createEnemy("gnome",refLink,400,200));
                enemies.add(createEnemy("gnome",refLink,700,200));
                enemies.add(createEnemy("gnome",refLink,1200,200));
                enemies.add(createEnemy("gnome",refLink,1800,200));
                enemies.add(createEnemy("gnome",refLink,2500,100));
                enemies.add(createEnemy("gnome",refLink,2500,900));
                enemies.add(createEnemy("gnome",refLink,1500,900));
                enemies.add(createEnemy("gnome",refLink,350,650));
                enemies.add(createEnemy("gnome",refLink,250,1250));
                enemies.add(createEnemy("gnome",refLink,500,1450));
                enemies.add(createEnemy("gnome",refLink,1350,1200));
                enemies.add(createEnemy("gnome",refLink,2000,1450));
                break;
            case "Medium":
                enemies.add(createEnemy("crab",refLink,712,192));
                enemies.add(createEnemy("crab",refLink,1510,70));
                enemies.add(createEnemy("crab",refLink,1950,480));
                enemies.add(createEnemy("crab",refLink,5192,2152));
                enemies.add(createEnemy("crab",refLink,1200,740));
                enemies.add(createEnemy("crab",refLink,2087,860));
                enemies.add(createEnemy("crab",refLink,2850,640));
                enemies.add(createEnemy("crab",refLink,3042,777));
                enemies.add(createEnemy("crab",refLink,3192,907));
                enemies.add(createEnemy("crab",refLink,3035,230));
                enemies.add(createEnemy("crab",refLink,1155,1972));
                enemies.add(createEnemy("crab",refLink,490,2200));
                enemies.add(createEnemy("crab",refLink,1302,3130));
                enemies.add(createEnemy("crab",refLink,1907,2482));
                enemies.add(createEnemy("crab",refLink,2952,3200));
                enemies.add(createEnemy("crab",refLink,292,2140));
                enemies.add(createEnemy("crab",refLink,4925,1355));
                enemies.add(createEnemy("crab",refLink,5277,1437));
                enemies.add(createEnemy("crab",refLink,1842,3370));
                enemies.add(createEnemy("crab",refLink,2765,2125));
                enemies.add(createEnemy("crab",refLink,4922,3345));
                break;
            case "Hard":
                enemies.add(createEnemy("golem",refLink,450,200));
                enemies.add(createEnemy("golem",refLink,900,600));
                enemies.add(createEnemy("golem",refLink,1400,100));
                enemies.add(createEnemy("golem",refLink,1400,700));
                enemies.add(createEnemy("golem",refLink,2300,700));
                enemies.add(createEnemy("boss",refLink,3200,400));
                break;

        }
    }

    public void SetMap(String path) {

        refLink.GetMap().LoadMap(path);
        gameScore.resetLevelKills();

        if (path.equals("/maps/plaja.txt")) {
            currentLevel = "Medium";
            addEnemiesForLevel(currentLevel);
        } else if (path.equals("/maps/padure.txt")) {
            currentLevel = "Easy";
            addEnemiesForLevel(currentLevel);
        } else if (path.equals("/maps/pestera.txt")) {
            currentLevel = "Hard";
            addEnemiesForLevel(currentLevel);
        }

        gameScore.resetScore();
        gameOver = new GameOver(gameScore, gameTimer, currentLevel);
    }

    @Override
    public void Update(KeyManager keyManager) {
        if (keyManager.pause) {
            gameTimer.pause();
            State.SetState(refLink.GetGame().pauseState);
            keyManager.pause = false;
            return;
        }
        if (isDead || levelCompleted) {
            if (System.currentTimeMillis() - deathTime >= DEATH_DELAY) {
                State.SetState(refLink.GetGame().menuState);
            }
            return;
        }

        if (CheckLevelCompletion()) {
            levelCompleted = true;
            StopLevelTimer();
            deathTime = System.currentTimeMillis();

            MenuState menuState = (MenuState)refLink.GetGame().menuState;
            menuState.setLastPlayedLevel(currentLevel);
            menuState.setLastGameWon(true);

            highScore.addScore(currentLevel, gameScore, gameTimer);

        }

        map.Update();
        hero.Update();

        if (hero.getCurrentHealth() <= 0 && !isDead) {
            isDead = true;
            deathTime = System.currentTimeMillis();
            StopLevelTimer();

            // Update menu state with loss information
            MenuState menuState = (MenuState)refLink.GetGame().menuState;
            menuState.setLastPlayedLevel(currentLevel);
            menuState.setLastGameWon(false);
        }

        Iterator<Enemy> it = enemies.iterator();
        while (it.hasNext()) {
            Enemy enemy = it.next();
            enemy.Update();

            if (enemy.getBounds().intersects(hero.getBounds())) {
                enemy.setAttacking(true);
            } else {
                enemy.setAttacking(false);
            }

            boolean shouldRemove = false;

            if (enemy instanceof Gnome) {
                shouldRemove = ((Gnome) enemy).isDeadAnimationFinished();
            } else if (enemy instanceof Crab) {
                shouldRemove = ((Crab) enemy).isDeadAnimationFinished();
            } else if (enemy instanceof Golem) {
                shouldRemove = ((Golem) enemy).isExplosionFinished();
            } else if (enemy instanceof Boss) {
                shouldRemove = ((Boss) enemy).isDeadAnimationFinished();
                if (currentLevel.equals("Hard") && !bossTilesChanged && shouldRemove) {
                    map.tiles[1][0][80] = 36;
                    map.tiles[1][1][80] = 37;
                    map.tiles[1][2][80] = 38;
                    map.tiles[1][3][80] = -1;
                    map.tiles[1][4][80] = -1;
                    map.tiles[1][5][80] = -1;
                    map.tiles[1][6][80] = 121;
                    map.tiles[1][0][81] = 36;
                    map.tiles[1][1][81] = 37;
                    map.tiles[1][2][81] = 38;
                    map.tiles[1][3][81] = -1;
                    map.tiles[1][4][81] = -1;
                    map.tiles[1][5][81] = -1;
                    map.tiles[1][6][81] = 40;
                    bossTilesChanged = true;
                }
            }

            if (shouldRemove) {
                it.remove();
            }
        }

        refLink.GetGame().GetCamera().centerOnHero(hero);
    }

    @Override
    public void Draw(Graphics g) {
        map.Draw(g);

        for(Enemy enemy : enemies)
            enemy.Draw(g);

        // Afisam scor/timp/morti stanga
        gameOver.JoacaTable(g);

        if (isDead) {
            gameOver.Lose(g, refLink.GetWidth(), refLink.GetHeight());
        }
        else if (levelCompleted) {
            gameOver.Win_Level(g, refLink.GetWidth(), refLink.GetHeight(),currentLevel);
        }

        hero.Draw(g);
    }

    public void ResetLevel() {
        hero = new Hero(refLink, 100, 100);
        refLink.SetHero(hero);

        enemies.clear();
        addEnemiesForLevel(currentLevel);

        switch (currentLevel) {
            case "Easy":
                refLink.GetMap().LoadMap("/maps/padure.txt");
                break;
            case "Medium":
                refLink.GetMap().LoadMap("/maps/plaja.txt");
                break;
            case "Hard":
                refLink.GetMap().LoadMap("/maps/pestera.txt");
                break;
        }

        refLink.GetGame().GetCamera().centerOnHero(hero);

        isDead = false;
        levelCompleted = false;
        StartLevelTimer();
    }
    public String getCurrentMapPath() {
        switch(currentLevel) {
            case "Easy": return "/maps/padure.txt";
            case "Medium": return "/maps/plaja.txt";
            case "Hard": return "/maps/pestera.txt";
            default: return "";
        }
    }

    public Hero getHero() {
        return hero;
    }

    public List<Enemy> getEnemies() {return enemies;}

    public GameScore getGameScore() {
        return gameScore;
    }

    public GameTimer getGameTimer() {
        return gameTimer;
    }

    public String getCurrentLevel() {
        return currentLevel;
    }

}