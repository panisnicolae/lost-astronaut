package PaooGame.States;

import PaooGame.Input.*;
import PaooGame.RefLinks;

import java.awt.*;

public abstract class State {
    private static State previousState = null;
    private static State currentState = null;
    protected RefLinks refLink;

    public State(RefLinks refLink) {
        try {
            this.refLink = refLink;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static void SetState(State state) {
        previousState = currentState;
        currentState = state;
    }
    public static State GetPreviousState() {
        return previousState;
    }

    public static State GetState() {
        return currentState;
    }
    public abstract void Update(KeyManager keyManager);

    public abstract void Draw(Graphics g);
}
