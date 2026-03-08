package PaooGame.GameManagment;

public class GameScore {
    private int score;
    private int levelEnemiesKilled;
    private final int CRAB_SCORE = 30;
    private final int GNOME_SCORE = 15;
    private final int GOLEM_SCORE = 45;

    public GameScore() {
        reset();
    }

    public void addScore(String Type) {
        switch(Type) {
            case "Crab": score += CRAB_SCORE; break;
            case "Gnome": score += GNOME_SCORE; break;
            case "Golem": score += GOLEM_SCORE; break;
        }
        levelEnemiesKilled++;
    }
    public void setScore(int score) {
        this.score = score;
    }

    public void reset() {
        score = 0;
        levelEnemiesKilled = 0;
    }

    public int getScore() {
        return score;
    }

    public int getEnemiesKilled() {
        return levelEnemiesKilled;
    }

    public void resetLevelKills() {
        levelEnemiesKilled = 0;
    }


    /// (scor_curent + bonus_completare + bonus_ucideri) * factor_timp * multiplier_dificultate
    public int calculateFinalScore(GameTimer timer, String difficulty) {
        long timeTaken = timer.getTime() / 1000;
        float timeFactor = calculateTime(timeTaken);
        float difficultyMultiplier = getDifficult(difficulty);
        float completionBonus = getCompletionBonus(difficulty);
        float killsBonus = calculateKillsBonus(difficulty);

        int finalScore = Math.round((score + completionBonus + killsBonus) * timeFactor * difficultyMultiplier);

        return finalScore;
    }


    public void resetScore() {
        this.score = 0;
    }

    private float calculateTime(long timeTaken) {
        if (timeTaken < 120) return 1.5f;
        if (timeTaken < 180) return 1.2f;
        if (timeTaken < 320) return 1.0f;
        return 0.8f;
    }

    private float getDifficult(String difficulty) {
        switch(difficulty) {
            case "Easy": return 0.8f;
            case "Hard": return 1.5f;
            default: return 1.0f;
        }
    }

    private float getCompletionBonus(String difficulty) {
        switch(difficulty) {
            case "Easy": return 50;
            case "Medium": return 70;
            case "Hard": return 100;
            default: return 0;
        }
    }

    private float calculateKillsBonus(String difficulty) {
        int totalEnemies = getTotalEnemies(difficulty);
        return totalEnemies > 0 ? ((float)levelEnemiesKilled / totalEnemies) * 50 : 0;
    }

    private int getTotalEnemies(String difficulty) {
        switch(difficulty) {
            case "Easy": return 12;
            case "Medium": return 21;
            case "Hard": return 7;
            default: return 0;
        }
    }
}