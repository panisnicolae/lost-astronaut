package PaooGame.Input;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class MouseManager implements MouseListener {

    private int mouseX, mouseY;
    private boolean leftPressed = false;
    private boolean clickDetected = false;

    public boolean isClickDetected() {
        return clickDetected;
    }

    public int getMouseX() {
        return mouseX;
    }

    public int getMouseY() {
        return mouseY;
    }

    @Override
    public void mouseClicked(MouseEvent e) { }

    @Override
    public void mousePressed(MouseEvent e) {
        if(e.getButton() == MouseEvent.BUTTON1) {
            leftPressed = true;
        }
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        if(e.getButton() == MouseEvent.BUTTON1) {
            clickDetected = true;
            mouseX = e.getX();
            mouseY = e.getY();
            leftPressed = false;
        }
    }

    public void resetClick() {
        clickDetected = false;
    }

    @Override
    public void mouseEntered(MouseEvent e) { }

    @Override
    public void mouseExited(MouseEvent e) { }
}