package PaooGame.Items;

import PaooGame.Graphics.Assets;
import PaooGame.RefLinks;
import PaooGame.Tiles.Tile;

import java.awt.*;
import java.awt.image.BufferedImage;

public class Bullet extends Projectile {
    private int width = 16, height = 16;
    private float speed = 10;
    private BufferedImage image;

    // Stare activă/inactivă (dacă glonțul trebuie să mai fie desenat și actualizat)
    private boolean active = true;

    public Bullet(RefLinks refLink, float x, float y, boolean directionLeft) {
        super(refLink, x, y, 16, 16, directionLeft); // apelează constructorul clasei părinte
        this.image = Assets.bullet; // setează imaginea glonțului
    }

    // Actualizează poziția glonțului și verifică coliziunea cu tile-uri solide
    @Override
    public void Update() {
        if (!active) return; // dacă glonțul nu este activ, nu face nimic

        // Deplasare spre stânga sau dreapta în funcție de direcție
        if (directionLeft)
            x -= speed;
        else
            x += speed;

        // Verifică coliziunea cu hărțile (tile-uri)
        checkTileCollision();
    }

    // Verifică dacă glonțul a lovit un tile solid
    private void checkTileCollision() {
        // Calculează coordonatele tile-ului pe hartă
        int tileX = (int)(x / Tile.TILE_WIDTH);
        int tileY = (int)(y / Tile.TILE_HEIGHT);

        // Verifică dacă tile-ul este în interiorul hărții
        if (tileX >= 0 && tileX < refLink.GetMap().getWidth() && tileY >= 0 && tileY < refLink.GetMap().getHeight()) {

            // Obține toate straturile de tile-uri
            int[][][] tileIds = refLink.GetMap().getTiles();

            // Iterează prin toate straturile pentru a verifica coliziunea
            for (int layer = 0; layer < tileIds.length; layer++) {
                int tileId = tileIds[layer][tileY][tileX];

                // Verifică dacă tile-ul este valid și solid
                if (tileId >= 0 && tileId < Tile.tiles.length) {
                    Tile tile = Tile.tiles[tileId];
                    if (tile != null && tile.IsSolid()) {
                        active = false; // dezactivează glonțul dacă lovește ceva solid
                        return;
                    }
                }
            }
        }
    }

    // Desenează glonțul pe ecran
    @Override
    public void Draw(Graphics g) {
        if (!active) return; // nu desenează dacă glonțul nu e activ

        // Coordonatele camerei pentru poziționare corectă
        float cameraX = refLink.GetGame().GetCamera().getXOffset();
        float cameraY = refLink.GetGame().GetCamera().getYOffset();

        if (directionLeft) {
            // Desenează glonțul oglindit pe orizontală dacă se deplasează la stânga
            g.drawImage(image,
                    (int) (x - cameraX + width), // ajustare pentru oglindire
                    (int) (y - cameraY),
                    -width, height, null);
        } else {
            // Desenează normal dacă se deplasează la dreapta
            g.drawImage(image,
                    (int) (x - cameraX),
                    (int) (y - cameraY),
                    width, height, null);
        }
    }

    // Verifică dacă glonțul este activ
    public boolean isActive() {
        return active;
    }
}
