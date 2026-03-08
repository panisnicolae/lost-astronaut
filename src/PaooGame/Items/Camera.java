package PaooGame.Items;

import PaooGame.RefLinks;
import PaooGame.Items.Hero;

public class Camera {
    private float xOffset, yOffset;
    private RefLinks refLink;

    public Camera(RefLinks refLink, float xOffset, float yOffset) {
        this.refLink = refLink;
        this.xOffset = xOffset;
        this.yOffset = yOffset;
    }

    public void centerOnHero(Hero hero) {
        xOffset = hero.GetX() - refLink.GetWidth() / 2 + hero.GetWidth() / 2;
        yOffset = hero.GetY() - refLink.GetHeight() / 2 + hero.GetHeight() / 2;

        float speed = 0.1f; // 0.1f = încet, 1.0f = instant
        xOffset += (hero.GetX() - xOffset) * speed;
        yOffset += (hero.GetY() - yOffset) * speed;

        clampCamera();
    }


    public void move(float xAmt, float yAmt) {
        xOffset += xAmt;
        yOffset += yAmt;
        clampCamera();
    }

    private void clampCamera() {
        if (xOffset < 0) {
            xOffset = 0;
        }
        if (yOffset < 0) {
            yOffset = 0;
        }

        float mapWidth = refLink.GetMap().getWidth() * refLink.GetMap().getTileWidth();
        float mapHeight = refLink.GetMap().getHeight() * refLink.GetMap().getTileHeight();

        // Doar clamp-uim dacă harta e mai mare decât ecranul
        if (mapWidth > refLink.GetWidth()) {
            if (xOffset > mapWidth - refLink.GetWidth()) {
                xOffset = mapWidth - refLink.GetWidth();
            }
        }

        if (mapHeight > refLink.GetHeight()) {
            if (yOffset > mapHeight - refLink.GetHeight()) {
                yOffset = mapHeight - refLink.GetHeight();
            }
        }
    }

    public float getXOffset() {
        return xOffset;
    }

    public float getYOffset() {
        return yOffset;
    }
}