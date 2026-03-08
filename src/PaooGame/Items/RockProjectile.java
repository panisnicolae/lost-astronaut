package PaooGame.Items;

import PaooGame.Graphics.Assets;
import PaooGame.RefLinks;
import PaooGame.Tiles.Tile;

import java.awt.image.BufferedImage;

public class RockProjectile extends Projectile{
    private float speed = 3.0f;
    private float dx = 0;
    private float dy = 0;
    private BufferedImage image;
    private boolean active = true;

    public RockProjectile(RefLinks refLink, float x, float y, boolean directionLeft) {
        super(refLink, x, y, 16, 16, directionLeft);
        image = Assets.rockProjectile;
    }

    @Override
    public void Update() {
        if (!active) return;

        if (directionLeft)
            x -= speed;
        else
            x += speed;

        checkTileCollision();
    }

    public void setDirection(float dx, float dy) {
        this.dx = (dx) * speed;
        this.dy = (dy) * speed;
    }

    @Override
    public void Draw(java.awt.Graphics g) {
        if (!active) return;
        float cameraX = refLink.GetGame().GetCamera().getXOffset();
        float cameraY = refLink.GetGame().GetCamera().getYOffset();
        if (directionLeft) {
            g.drawImage(image,
                    (int) (x - cameraX + width),
                    (int) (y - cameraY),
                    -width, height, null);
        } else {
            g.drawImage(image,
                    (int) (x - cameraX),
                    (int) (y - cameraY),
                    width, height, null);

        }
    }

    private void checkTileCollision() {
        int tileX = (int)(x / Tile.TILE_WIDTH);
        int tileY = (int)(y / Tile.TILE_HEIGHT);

        if (tileX >= 0 && tileX < refLink.GetMap().getWidth() && tileY >= 0 && tileY < refLink.GetMap().getHeight()) {

            int[][][] tileIds = refLink.GetMap().getTiles();
            for (int layer = 0; layer < tileIds.length; layer++) {
                int tileId = tileIds[layer][tileY][tileX];
                if (tileId >= 0 && tileId < Tile.tiles.length) {
                    Tile tile = Tile.tiles[tileId];
                    if (tile != null && tile.IsSolid()) {
                        active = false;
                        return;
                    }
                }
            }
        }
    }
}
