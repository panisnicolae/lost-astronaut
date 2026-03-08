package PaooGame.DB;

import PaooGame.Items.*;
import PaooGame.GameManagment.GameScore;
import PaooGame.RefLinks;
import PaooGame.GameManagment.GameTimer;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LastSaveManager implements AutoCloseable{
    private Connection connection = null;
    private static final String DB_URL = "jdbc:sqlite:last_save.db";
    private RefLinks refLink;

    public LastSaveManager(RefLinks refLink) {
        initializeDatabase();
        this.refLink = refLink;
    }

    private void initializeDatabase() {

        try {
            //2. Înregistrarea driverului JDBC
            Class.forName("org.sqlite.JDBC");
            //3.Crearea unei conexiuni
            connection = DriverManager.getConnection(DB_URL);
            Statement stmt = connection.createStatement();


            String sql = "CREATE TABLE IF NOT EXISTS last_save (" +
                    "id INTEGER PRIMARY KEY DEFAULT 1," +
                    "map_path TEXT NOT NULL," +
                    "hero_x REAL NOT NULL," +
                    "hero_y REAL NOT NULL," +
                    "hero_hp INTEGER NOT NULL," +
                    "score INTEGER NOT NULL," +
                    "time_elapsed INTEGER NOT NULL," +
                    "CONSTRAINT one_row CHECK (id = 1))";


            stmt.execute(sql);

            sql = "CREATE TABLE IF NOT EXISTS last_save_enemies (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "type TEXT NOT NULL," +
                    "x REAL NOT NULL," +
                    "y REAL NOT NULL," +
                    "hp INTEGER NOT NULL)";

            stmt.execute(sql);
        } catch (ClassNotFoundException e) {
            System.err.println("Driver: " + e.getMessage());
        } catch (SQLException e) {
            System.err.println("Intializare: " + e.getMessage());
        }

    }

    public void saveGame(String mapPath, Hero hero, List<Enemy> enemies, GameScore gameScore, GameTimer gameTimer) {
        System.out.println("Încep salvare în baza de date...");
        try {
            connection.setAutoCommit(false);
            System.out.println("Șters date vechi...");
            try (Statement stmt = connection.createStatement()) {
                stmt.execute("DELETE FROM last_save");
                stmt.execute("DELETE FROM last_save_enemies");
            }

            String saveSql = "INSERT INTO last_save(map_path, hero_x, hero_y, hero_hp, score, time_elapsed) " +
                    "VALUES(?, ?, ?, ?, ?, ?)";
            try (PreparedStatement pstmt = connection.prepareStatement(saveSql)) {
                pstmt.setString(1, mapPath);
                pstmt.setFloat(2, hero.GetX());
                pstmt.setFloat(3, hero.GetY());
                pstmt.setInt(4, hero.getCurrentHealth());
                pstmt.setInt(5, gameScore.getScore());
                pstmt.setLong(6, gameTimer.getTime());
                pstmt.executeUpdate();
            }

            String enemySql = "INSERT INTO last_save_enemies(type, x, y, hp) VALUES(?, ?, ?, ?)";
            try (PreparedStatement pstmt = connection.prepareStatement(enemySql)) {
                for (Enemy enemy : enemies) {
                    pstmt.setString(1, getEnemyType(enemy));
                    pstmt.setFloat(2, enemy.GetX());
                    pstmt.setFloat(3, enemy.GetY());
                    pstmt.setInt(4, enemy.getHealth());
                    pstmt.addBatch();
                }
                //Adauga comenzile in batch pentru a face comit a tuturor deodata
                pstmt.executeBatch();
            }

            connection.commit();
            System.out.println("Salvare completă cu succes!");
        } catch (SQLException e) {
            try {
                connection.rollback();
                System.err.println("Eroare la salvare: " + e.getMessage());
            } catch (SQLException ex) {
                System.err.println("Eroare la rollback: " + ex.getMessage());
            }
        } finally {
            try {
                connection.setAutoCommit(true);
            } catch (SQLException e) {
                System.err.println("Eroare la resetarea auto-commit: " + e.getMessage());
            }
        }

    }

    private String getEnemyType(Enemy enemy) {
        if (enemy instanceof Crab) return "CRAB";
        if (enemy instanceof Gnome) return "GNOME";
        if (enemy instanceof Golem) return "GOLEM";
        if (enemy instanceof Boss) return "BOSS";
        return "UNKNOWN";
    }

    public GameState loadGame() {
        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM last_save LIMIT 1");

            if (rs.next()) {
                String mapPath = rs.getString("map_path");
                float heroX = rs.getFloat("hero_x");
                float heroY = rs.getFloat("hero_y");
                int heroHp = rs.getInt("hero_hp");
                int score = rs.getInt("score");
                long timeElapsed = rs.getLong("time_elapsed");


                List<Enemy> enemies = new ArrayList<>();
                ResultSet enemyRs = stmt.executeQuery("SELECT * FROM last_save_enemies");
                while (enemyRs.next()) {
                    String type = enemyRs.getString("type");
                    float x = enemyRs.getFloat("x");
                    float y = enemyRs.getFloat("y");
                    int hp = enemyRs.getInt("hp");


                    Enemy enemy = createEnemy(type, refLink, x, y);
                    if (enemy != null) {
                        enemy.setHealth(hp);
                        enemies.add(enemy);
                    }
                }


                return new GameState(mapPath, heroX, heroY, heroHp, score, timeElapsed, enemies);
            }
        } catch (SQLException e) {
            System.err.println("Nu putem incarca...: " + e.getMessage());
        }
        return null;
    }

    private Enemy createEnemy(String type, RefLinks refLink, float x, float y) {
        switch (type) {
            case "CRAB": return new Crab(refLink, x, y);
            case "GNOME": return new Gnome(refLink, x, y);
            case "GOLEM": return new Golem(refLink, x, y);
            case "BOSS": return new Boss(refLink, x, y);

            default: return null;
        }
    }

    @Override
    public void close() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        } catch (SQLException e) {
            System.err.println("Error closing database: " + e.getMessage());
        }
    }
}