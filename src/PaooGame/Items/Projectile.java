package PaooGame.Items;

import java.awt.*;
import java.awt.image.BufferedImage;

import PaooGame.RefLinks;
import PaooGame.Graphics.Assets;

public abstract class Projectile extends Item{
    protected boolean directionLeft;

    public Projectile(RefLinks reflink,float x, float y, int width, int height, boolean directionLeft) {
        super(reflink,x,y,width,height);
        this.directionLeft = directionLeft;
    }

    public boolean isOffScreen(int cameraX, int screenWidth) {
        return x + width < cameraX || x > cameraX + screenWidth;
    }

    public Rectangle getBounds() {
        return new Rectangle((int)x, (int)y, width, height);
    }
}