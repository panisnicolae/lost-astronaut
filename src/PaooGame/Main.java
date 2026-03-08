package PaooGame;


public class Main
{
    public static final int GAME_WIDTH = 1450;
    public static final int GAME_HEIGHT = 780;
    public static void main(String[] args)
    {
        Game paooGame = Game.getInstance("PaooGame", GAME_WIDTH, GAME_HEIGHT);
        paooGame.StartGame();
    }
}