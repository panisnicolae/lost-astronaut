package PaooGame.DB;

import PaooGame.GameManagment.GameScore;
import PaooGame.GameManagment.GameTimer;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class HighScore implements AutoCloseable{
    private Connection connection;
    private static final String DB_URL = "jdbc:sqlite:high_scores.db";

    public HighScore() {
        initializeDatabase();
    }

    private void initializeDatabase() {
        try {
            Class.forName("org.sqlite.JDBC");
            connection = DriverManager.getConnection(DB_URL);
            Statement stmt = connection.createStatement();

            String sql = "CREATE TABLE IF NOT EXISTS scores (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "level TEXT NOT NULL," +
                    "score INTEGER NOT NULL," +
                    "time INTEGER NOT NULL)";
            stmt.execute(sql);

            stmt.close();
        } catch (ClassNotFoundException | SQLException e) {
            System.err.println("Eroare intializare: " + e.getMessage());
        }
    }

    public void addScore(String level, GameScore gameScore, GameTimer timer) {
        int finalScore = gameScore.calculateFinalScore(timer, level);

        String sql = "INSERT INTO scores(level, score, time) VALUES(?,?,?)";

        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, level);
            pstmt.setInt(2, finalScore);
            pstmt.setLong(3, timer.getTime());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Erroare hight score: " + e.getMessage());
        }
    }


    public List<ScoreEntry> getTopScores(String level, int limit) {
        List<ScoreEntry> scores = new ArrayList<>();
        String sql = "SELECT level, score, time FROM scores WHERE level = ? " +
                "ORDER BY score DESC, time ASC LIMIT ?";

        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, level);
            pstmt.setInt(2, limit);

            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                scores.add(new ScoreEntry(rs.getInt("score"), rs.getLong("time"), level));
            }
        } catch (SQLException e) {
            System.err.println("Error getting high scores: " + e.getMessage());
        }

        return scores;
    }

    public static class ScoreEntry {
        public final int score;
        public final long time;
        public final String level;

        public ScoreEntry(int score, long time, String level) {
            this.score = score;
            this.time = time;
            this.level = level;
        }

        public String getFormattedTime() {
            long seconds = time / 1000;
            long minutes = seconds / 60;
            seconds = seconds % 60;
            return String.format("%02d:%02d", minutes, seconds);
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