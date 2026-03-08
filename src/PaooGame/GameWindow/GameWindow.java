package PaooGame.GameWindow;

import javax.swing.*;
import java.awt.*;

public class GameWindow
{
    private JFrame  wndFrame;
    private String  wndTitle;
    private int     wndWidth;
    private int     wndHeight;
    private Canvas canvas;
    private ImageIcon image_logo;


    public GameWindow(String title,int width,int height){
        wndTitle    = title;
        wndWidth    = width;
        wndHeight   = height;
        wndFrame    = null;
    }

    public JFrame GetWndFrame()
    {
        return wndFrame;
    }

    public int GetWndWidth()
    {
        return wndWidth;
    }

    public int GetWndHeight()
    {
        return wndHeight;
    }


    public void BuildGameWindow() {

        if (wndFrame != null) {
            return;
        }
        wndFrame = new JFrame(wndTitle);
        wndFrame.setSize(wndWidth, wndHeight);
        wndFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        wndFrame.setLocationRelativeTo(null);
        wndFrame.setUndecorated(false);//Păstrează decorarea standard a ferestrei
        wndFrame.setResizable(false);
        wndFrame.setVisible(true);

        canvas = new Canvas();
        canvas.setPreferredSize(new Dimension(wndWidth, wndHeight));

        wndFrame.add(canvas);
        wndFrame.pack();
        image_logo = new ImageIcon("./res/textures/logo.png");
        wndFrame.setIconImage(image_logo.getImage());
    }

    public Canvas GetCanvas()
    {
        return canvas;
    }

}

