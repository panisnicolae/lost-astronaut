package PaooGame.Input;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyManager implements KeyListener {
    private boolean[] keys;
    public boolean up;
    public boolean down;
    public boolean left;
    public boolean right;
    public boolean pause;
    public boolean shoot;
    public boolean enter;

    public KeyManager(){
        keys = new boolean[256];
    }

    public void Update()
    {
        up    = keys[KeyEvent.VK_W];
        down  = keys[KeyEvent.VK_S];
        left  = keys[KeyEvent.VK_A];
        right = keys[KeyEvent.VK_D];
        pause = keys[KeyEvent.VK_G];
        shoot = keys[KeyEvent.VK_SPACE];
        enter = keys[KeyEvent.VK_ENTER];
    }

    // Tasta a fost apasata din cauza asta starea curenta key[butonului] este true si se mentine atat timp cat ea este apasata
    @Override
    public void keyPressed(KeyEvent e) {
        int keyCode = e.getKeyCode();
        if (keyCode >= 0 && keyCode < keys.length) {
            keys[keyCode] = true;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int keyCode = e.getKeyCode();
        if (keyCode >= 0 && keyCode < keys.length) {
            keys[keyCode] = false;
        }
    }

    @Override
    public void keyTyped(KeyEvent e)
    {

    }

}
