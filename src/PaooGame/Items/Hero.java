package PaooGame.Items;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import PaooGame.RefLinks;
import PaooGame.Graphics.Assets;
import PaooGame.Tiles.Tile;

public class Hero extends Character
{

    private int frameIndex = 0;     // Indexul pentru cadrul animatiei
    private int frameDelay = 8;   //deplay
    private int frameCounter = 0;
    private BufferedImage[] walk_Frame;
    protected BufferedImage image;
    private boolean faceLeft = false;
    private ArrayList<Bullet> bullets = new ArrayList<>();
    private long lastShotTime = 0;
    private final long SHOOT_COOLDOWN = 300;

    /// EFECT DE DAMAGE
    private boolean isFlashing = false;
    private long flashStartTime = 0;
    private final long FLASH_DURATION = 250;
    private int flashCount = 0;
    private final int MAX_FLASHES = 1;
    private long lastDamageTime = 0;
    private final long DAMAGE_COOLDOWN = 1000;

    /// Pentru HP PERSONAJ PRINCIPAL
    private int maxHealth = 20;
    private int currentHealth = maxHealth;
    private Font healthFont = new Font("Arial", Font.BOLD, 20);
    private Color backgroundColor = new Color(30, 30, 30, 200);
    private Color healthColor = new Color(0, 200, 100);
    private Color borderColor = new Color(150, 150, 150);
    private Color textColor = Color.WHITE;


    public Hero(RefLinks refLink, float x, float y)
    {
        super(refLink, x,y, Character.DEFAULT_CREATURE_WIDTH, Character.DEFAULT_CREATURE_HEIGHT);
        walk_Frame = Assets.astronaut_walk;
        image = walk_Frame[0];

        ///Stabilieste pozitia relativa si dimensiunea dreptunghiului de coliziune, starea implicita(normala)
        normalBounds.x = 16;
        normalBounds.y = 16;
        normalBounds.width = 16;
        normalBounds.height = 32;
        bounds = new Rectangle(16,32,32,32);
        speed = 4f;
    }




    @Override
    public void Update() {
        if (isFlashing) {
            long currentTime = System.currentTimeMillis();
            if (currentTime - flashStartTime > FLASH_DURATION) {
                flashCount++;
                flashStartTime = currentTime;

                if (flashCount >= MAX_FLASHES) {
                    isFlashing = false;
                    flashCount = 0;
                }
            }
        }
        GetInput();
        Move();

        if (xMove != 0 || yMove != 0) {
            frameCounter++;
            if (xMove < 0)
                faceLeft = true;
            else if (xMove > 0)
                faceLeft = false;
            if (frameCounter >= frameDelay) {
                frameIndex++;
                if (frameIndex >= walk_Frame.length)
                    frameIndex = 0;
                frameCounter = 0;
            }
        } else {
            frameIndex = 0;
            frameCounter = 0;
        }
        image = walk_Frame[frameIndex];

        checkDamagingTiles();

        int cameraX = (int)refLink.GetGame().GetCamera().getXOffset();
        int screenWidth = refLink.GetWidth();

        for (int i = 0; i < bullets.size(); i++) {
            Projectile p = bullets.get(i);
            p.Update();
            if (p.isOffScreen(cameraX, screenWidth) || !((Bullet) p).isActive()) {
                bullets.remove(i);
                i--;
            }
        }
    }

    private void checkDamagingTiles() {
        long currentTime = System.currentTimeMillis();
        if(currentTime - lastDamageTime < DAMAGE_COOLDOWN || isFlashing) {
            return;
        }

        int[][][] tileIds = refLink.GetMap().getTiles();
        int tileX = (int)(x / Tile.TILE_WIDTH);
        int tileY = (int)(y / Tile.TILE_HEIGHT);

        for(int i = -1; i <= 1; i++) {
            for(int j = -1; j <= 1; j++) {
                int checkX = tileX + i;
                int checkY = tileY + j;

                /// margini
                if(checkX >= 0 && checkX < tileIds[0][0].length && checkY >= 0 && checkY < tileIds[0].length) {

                    // In cazul in care avem LAYERR1 si LAYER2 le verifica pe ambele
                    for(int layer = 0; layer < tileIds.length; layer++) {
                        int tileId = tileIds[layer][checkY][checkX];
                        if(tileId >= 0 && tileId < Tile.tiles.length) {
                            Tile tile = Tile.tiles[tileId];
                            if(tile != null && tile.IsDangerous()) {
                                Rectangle tileBounds = new Rectangle(
                                        checkX * Tile.TILE_WIDTH,
                                        checkY * Tile.TILE_HEIGHT,
                                        Tile.TILE_WIDTH,
                                        Tile.TILE_HEIGHT
                                );
                                if(getBounds().intersects(tileBounds)) {
                                    if (currentHealth > 0) {
                                        takeDamage(1);
                                    }
                                    lastDamageTime = currentTime;
                                    return;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private void GetInput()
    {
        ///Implicit eroul nu trebuie sa se deplaseze daca nu este apasata o tasta
        xMove = 0;
        yMove = 0;
        ///Verificare apasare tasta "sus"
        if(refLink.GetKeyManager().up)
        {
            yMove = -speed;
        }
        ///Verificare apasare tasta "jos"
        if(refLink.GetKeyManager().down)
        {
            yMove = speed;
        }
        ///Verificare apasare tasta "left"
        if(refLink.GetKeyManager().left)
        {
            xMove = -speed;
        }
        ///Verificare apasare tasta "dreapta"
        if(refLink.GetKeyManager().right)
        {
            xMove = speed;
        }
        if (refLink.GetKeyManager().shoot) {
            Shoot();  // metoda creată anterior care adaugă un nou proiectil
        }
    }

    @Override
    public void Draw(Graphics g) {
        if (isFlashing && (flashCount % 2 == 0)) {
            ///ROSU
            if(faceLeft) {
                g.drawImage(createRedVersion(image), (int)(x-refLink.GetGame().GetCamera().getXOffset()+width), (int)(y-refLink.GetGame().GetCamera().getYOffset()), -width, height, null);
            } else {
                g.drawImage(createRedVersion(image), (int)(x-refLink.GetGame().GetCamera().getXOffset()), (int)(y-refLink.GetGame().GetCamera().getYOffset()), width, height, null);
            }
        } else {
            if(faceLeft) {
                g.drawImage(image, (int)(x-refLink.GetGame().GetCamera().getXOffset()+width), (int)(y-refLink.GetGame().GetCamera().getYOffset()), -width, height, null);
            } else {
                g.drawImage(image, (int)(x-refLink.GetGame().GetCamera().getXOffset()), (int)(y-refLink.GetGame().GetCamera().getYOffset()), width, height, null);
            }
        }
        for (Bullet p : bullets) {
            p.Draw(g);
        }

        drawHealthBar(g);
    }


    private BufferedImage createRedVersion(BufferedImage original) {
        BufferedImage redImage = new BufferedImage(original.getWidth(), original.getHeight(), BufferedImage.TYPE_INT_ARGB);

        /// Iteram Pixel cu Pixel
        for (int y = 0; y < original.getHeight(); y++) {
            for (int x = 0; x < original.getWidth(); x++) {
                /// 32 de biti
                int pixel = original.getRGB(x, y);
                // Păstrează transparența( >> cate odata pastreaza semnul)
                int alpha = (pixel >> 24) & 0xff;
                /// Ii dam o culoare rosiatica (200,50,50)
                redImage.setRGB(x, y, (alpha << 24) | (200 << 16) | (50 << 8) | 50);
            }
        }
        return redImage;
    }

    private void drawHealthBar(Graphics g) {
        int barWidth = 200;
        int barHeight = 30;
        int xPos = refLink.GetWidth() - barWidth - 20;//20px
        int yPos = 20;

        g.setColor(backgroundColor);
        g.fillRoundRect(xPos, yPos, barWidth, barHeight, 10, 10);

        g.setColor(healthColor);
        int currentWidth = (int)((float)currentHealth / maxHealth * barWidth);
        g.fillRoundRect(xPos, yPos, currentWidth, barHeight, 10, 10);

        g.setColor(borderColor);
        g.drawRoundRect(xPos, yPos, barWidth, barHeight, 10, 10);

        g.setFont(healthFont);
        g.setColor(textColor);
        String healthText = "HP: " + currentHealth + " / " + maxHealth;

        /// Latimea textului
        FontMetrics fm = g.getFontMetrics();
        int textX = xPos + (barWidth - fm.stringWidth(healthText)) / 2;
                                                                /// baseline. getAscent() măsoară distanța de la această linie până la partea de sus a textulu
        int textY = yPos + ((barHeight - fm.getHeight()) / 2) + fm.getAscent();

        g.drawString(healthText, textX, textY);

        if (currentHealth < maxHealth * 0.3) {
            g.setColor(new Color(255, 50, 50, 70));
            g.fillRoundRect(xPos, yPos, barWidth, barHeight, 10, 10);
        }
    }

    private void Shoot() {
        long currentTime = System.currentTimeMillis();
        if(currentTime - lastShotTime < SHOOT_COOLDOWN)
        {
            return;
        }

        lastShotTime = currentTime;

        float bulletX = x + width / 2;
        float bulletY = y + height / 2;
        bullets.add(new Bullet(refLink,bulletX, bulletY, faceLeft));
    }

    public void takeDamage(int damage) {
        if (damage <= 0) return;

        int previousHealth = currentHealth;
        currentHealth -= damage;
        if (currentHealth < 0)
            currentHealth = 0;

        if (currentHealth < previousHealth) {
            startFlashing();
        }
        if(currentHealth <=0){
            refLink.GetGame().playState.StopLevelTimer();
        }
    }
    private void startFlashing() {
        isFlashing = true;
        flashStartTime = System.currentTimeMillis();
        flashCount = 0;
    }

    public ArrayList<Bullet> getBullets() {
        return bullets;
    }

    public int getCurrentHealth() {
        return currentHealth;
    }


    @Override
    public float GetX() {
        return super.GetX();
    }
    public float GetY()
    {
        return super.GetY();
    }
    public void setCurrentHealth(int health) {
        this.currentHealth = health;
        if (this.currentHealth > maxHealth) {
            this.currentHealth = maxHealth;
        }
    }
}