package PaooGame.States;

import PaooGame.Input.KeyManager;
import PaooGame.RefLinks;
import PaooGame.DB.LastSaveManager;

import java.awt.*;

public class PauseState extends State {
    private final LastSaveManager saveManager;
    private final String[] options = {"Continue", "Exit to Menu"};
    private int currentSelection = 0;

    public PauseState(RefLinks refLink) {
        super(refLink);
        saveManager = new LastSaveManager(refLink);
    }

    @Override
    public void Update(KeyManager keyManager) {

        /// Verificam de fiecare data daca putem sa ne miscam jos sau sus in meniu
        if (keyManager.down && currentSelection < options.length - 1) {
            currentSelection++;
            keyManager.down = false;
        } else if (keyManager.up && currentSelection > 0) {
            currentSelection--;
            keyManager.up = false;
        }

        if (keyManager.enter) {
            selectOption();
            /// Asigurarea că o singură acțiune este executată per apăsare
            keyManager.enter = false;
        }
    }


    private void selectOption() {
        switch (currentSelection) {
            case 0:
                continueGame();
                break;
            case 1:
                exitToMenu();
                break;
        }
    }

    private void continueGame() {
        refLink.GetGame().playState.getGameTimer().resume();
        State.SetState(refLink.GetGame().playState);
    }

    private void exitToMenu() {
        saveCurrentGame();
        refLink.GetGame().playState.getGameTimer().reset();
        refLink.GetGame().playState.ResetLevel();
        State.SetState(refLink.GetGame().menuState);
    }


    private void saveCurrentGame() {
        if (State.GetPreviousState() instanceof PlayState) {
            PlayState playState = (PlayState) State.GetPreviousState();
            try {
                System.out.println("Autosaving game state on pause...");
                saveManager.saveGame(playState.getCurrentMapPath(), playState.getHero(), playState.getEnemies(), playState.getGameScore(), playState.getGameTimer());
                System.out.println("Game state saved successfully on pause");
            } catch (Exception e) {
                System.err.println("Error saving game on pause: " + e.getMessage());
            }
        }
    }

    @Override
    public void Draw(Graphics g) {
        if (State.GetPreviousState() != null) {
            State.GetPreviousState().Draw(g);
            g.setColor(new Color(0, 0, 0, 150));
            g.fillRect(0, 0, refLink.GetWidth(), refLink.GetHeight());
        }


        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 50));
        String title = "GAME PAUSED";
        int titleWidth = g.getFontMetrics().stringWidth(title);
        g.drawString(title, (refLink.GetWidth() - titleWidth) / 2, 200);


        g.setFont(new Font("Arial", Font.BOLD, 36));
        for (int i = 0; i < options.length; i++) {
            if (i == currentSelection) {
                g.setColor(Color.YELLOW);
            } else {
                g.setColor(Color.WHITE);
            }

            int optionWidth = g.getFontMetrics().stringWidth(options[i]);
            g.drawString(options[i], (refLink.GetWidth() - optionWidth) / 2, 300 + i * 70);
        }


        g.setColor(Color.LIGHT_GRAY);
        g.setFont(new Font("Arial", Font.PLAIN, 20));
        String instructions = "Use UP/DOWN arrows to select, ENTER to confirm";
        int instrWidth = g.getFontMetrics().stringWidth(instructions);
        g.drawString(instructions, (refLink.GetWidth() - instrWidth) / 2, 500);
    }
}