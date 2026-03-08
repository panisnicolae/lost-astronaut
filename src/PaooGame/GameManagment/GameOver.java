package PaooGame.GameManagment;

import java.awt.*;
import java.awt.FontMetrics;

public class GameOver {
    private final GameScore gameScore;
    private final GameTimer gameTimer;
    private final String difficulty;
    private Font largeFont;
    private Font mediumFont;
    private Font smallFont;

    public GameOver(GameScore gameScore, GameTimer gameTimer, String difficulty) {
        this.gameScore = gameScore;
        this.gameTimer = gameTimer;
        this.difficulty = difficulty;
        this.largeFont = new Font("Arial", Font.BOLD, 96);
        this.mediumFont = new Font("Arial", Font.BOLD, 24);
        this.smallFont = new Font("Arial", Font.PLAIN, 20);
    }

    public void JoacaTable(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(mediumFont);
        g.drawString("Time: " + gameTimer.getFormattedTime(), 20, 40);
        g.drawString("Score: " + gameScore.getScore(), 20, 70);
    }


    public void Lose(Graphics g, int screenWidth, int screenHeight) {
        g.setColor(new Color(0, 0, 0, 200));
        g.fillRect(0, 0, screenWidth, screenHeight);

        g.setColor(Color.RED);
        g.setFont(largeFont);
        String deathText = "YOU DIED";
        drawCenteredText(g,deathText,screenWidth,screenHeight -340);

        g.setColor(Color.WHITE);
        g.setFont(smallFont);
        drawCenteredText(g, "Enemies killed: " + gameScore.getEnemiesKilled(), screenWidth, screenHeight - 120);
        drawCenteredText(g, "Time taken: " + (gameTimer.getTime() / 1000) + " seconds", screenWidth, screenHeight-90);
        drawCenteredText(g, "Difficulty: " + difficulty, screenWidth, screenHeight - 60);
        drawCenteredText(g, "Total Score: " + gameScore.calculateFinalScore(gameTimer, difficulty), screenWidth, screenHeight - 30);

    }

    public void Win_Level(Graphics g, int screenWidth, int screenHeight, String levelName) {
        g.setColor(new Color(0, 0, 0, 200));
        g.fillRect(0, 0, screenWidth, screenHeight);

        g.setColor(Color.YELLOW);
        g.setFont(largeFont);
        String completeText ="LEVEL " + levelName.toUpperCase() + " COMPLETED!";
        drawCenteredText(g,completeText,screenWidth,screenHeight -340);

        g.setColor(Color.WHITE);
        g.setFont(smallFont);
        drawCenteredText(g, "Enemies killed: " + gameScore.getEnemiesKilled(), screenWidth, screenHeight - 120);
        drawCenteredText(g, "Time taken: " + (gameTimer.getTime() / 1000) + " seconds", screenWidth, screenHeight -90);
        drawCenteredText(g, "Difficulty: " + difficulty, screenWidth, screenHeight - 60);
        drawCenteredText(g, "Level Score: " + gameScore.calculateFinalScore(gameTimer, levelName), screenWidth, screenHeight - 30);


    }

    private void drawCenteredText(Graphics g, String text, int screenWidth, int yPos) {
        FontMetrics fm = g.getFontMetrics();
        int x = (screenWidth - fm.stringWidth(text)) / 2;
        g.drawString(text, x, yPos);
    }

}