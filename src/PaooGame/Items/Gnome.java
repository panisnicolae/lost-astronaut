package PaooGame.Items;

import PaooGame.Graphics.Assets;
import PaooGame.RefLinks;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;

public class Gnome extends Enemy{
    private int frameIndex = 0;
    private int frameDelay = 8;
    private int frameCounter = 0;
    private List<BufferedImage>[] gnomeFrames;
    private boolean faceLeft = false;

    //proiectile
    private List<RockProjectile> rocks = new ArrayList<>();
    private long lastThrowTime = 0;
    private final long THROW_COOLDOWN = 4000;

    //efect de damage
    private boolean isFlashing = false;
    private long flashStartTime = 0;
    private final long FLASH_DURATION = 100; //0.2 secunde
    private int flashCount = 0;
    private final int MAX_FLASHES = 3;

    private boolean isActive = false;
    private boolean isAttack = false;
    private boolean isDead = false;
    private long deathTime = 0;
    private float activationDistance = 500f;  // Distanța minimă la care se activează
    private float minApproachDistance = 300f;  // Distanța minimă de la erou la care se poate apropia
    private float throwMinDistance = 50f;   // Distanța minimă la care începe să arunce
    private float throwMaxDistance = 500f;  // Distanța maximă la care poate arunca
    private int idleAnimationRow = 0;
    private int walkAnimationRow = 1;
    private int AttackAnimationRow = 2;
    private int deadAnimationRow = 3;

    public Gnome(RefLinks refLink, float x, float y) {
        super(refLink, x, y, 112, 56);

        gnomeFrames = Assets.gnome;

        normalBounds.x = (20 * 112)/56;
        normalBounds.y = (8*112)/56;
        normalBounds.width = (20*112)/56;
        normalBounds.height = (19*112)/56;
        bounds = normalBounds;
        enemyType = "GNOME";

        speed = 1.5f;
        life = 3;
    }

    @Override
    public void Update() {
        Hero hero = refLink.GetHero();
        if (hero == null) return;

        float playerX = hero.GetX();
        float playerY = hero.GetY();

        float dx = playerX - x;
        float dy = playerY - y;
        float distance = (float)Math.sqrt(dx*dx + dy*dy);

        isActive = distance < activationDistance;

        if (isDead) {
            if (frameIndex < gnomeFrames[deadAnimationRow].size() - 1) {
                frameCounter++;
                if (frameCounter >= frameDelay) {
                    frameIndex++;
                    frameCounter = 0;
                }
            }
            return;
        }

        if (life <= 0) {
            isDead = true;
            frameIndex = 0;
            frameCounter = 0;
            xMove = 0;
            yMove = 0;
            if (refLink.GetGame().playState != null) {
                refLink.GetGame().playState.AddScore("Gnome");
            }
            return;
        }

        if (isActive) {
            if (distance > 0) {
                dx /= distance;
                dy /= distance;
            }

            if (distance > minApproachDistance) {
                xMove = dx * speed;
                yMove = dy * speed;
            } else {
                xMove = 0;
                yMove = 0;
            }

            faceLeft = (dx < 0);

            Move();

            long now = System.currentTimeMillis();
            if (distance >= throwMinDistance && distance <= throwMaxDistance && now - lastThrowTime > THROW_COOLDOWN) {
                float dirX = hero.GetX() + hero.GetWidth() / 2f - (x + width / 2f);
                float dirY = hero.GetY() + hero.GetHeight() / 2f - (y + height / 2f);
                float dist = (float)Math.sqrt(dirX * dirX + dirY * dirY);
                if (dist != 0) {
                    dirX /= dist;
                    dirY /= dist;
                }
                RockProjectile rock = new RockProjectile(refLink, x + width / 2, y + height / 2-10, faceLeft);
                rock.setDirection(dirX, dirY);
                rocks.add(rock);
                lastThrowTime = now;

                isAttack = true;
                frameIndex = 0;
                frameCounter = 0;
            }
        } else {
            ///  Sta pe loc relaxat
            frameCounter++;
            if (frameCounter >= frameDelay * 2) {
                frameIndex = (frameIndex + 1) % gnomeFrames[idleAnimationRow].size();
                frameCounter = 0;
            }
        }

        if (isAttack) {
            frameCounter++;
            if (frameCounter >= frameDelay) {
                frameIndex++;
                frameCounter = 0;
                if (frameIndex >= gnomeFrames[AttackAnimationRow].size()) {
                    frameIndex = 0;
                    isAttack = false;
                }
            }
        } else if (xMove != 0 || yMove != 0) {
            // animație de mers
            frameCounter++;
            if (frameCounter >= frameDelay) {
                frameIndex = (frameIndex + 1) % gnomeFrames[walkAnimationRow].size();
                frameCounter = 0;
            }
        } else {
            frameCounter++;
            if (frameCounter >= frameDelay * 2) {
                frameIndex = (frameIndex + 1) % gnomeFrames[idleAnimationRow].size();
                frameCounter = 0;
            }
        }

        for (int i = 0; i < rocks.size(); i++) {
            RockProjectile rock = rocks.get(i);
            rock.Update();

            if (rock.getBounds().intersects(hero.getBounds())) {
                hero.takeDamage(1);
                rocks.remove(i);
                i--;
                continue;
            }

            if (rock.isOffScreen((int)refLink.GetGame().GetCamera().getXOffset(), refLink.GetGame().GetWidth())) {
                rocks.remove(i);
                i--;
            }
        }

        for (int i = 0; i < hero.getBullets().size(); i++) {
            Projectile projectile = hero.getBullets().get(i);

            if (projectile.getBounds().intersects(this.getBounds())) {
                this.takeDamage(1);
                startFlashing();
                hero.getBullets().remove(i);
                i--;
            }
        }

        if (isFlashing) {
            long currentTime = System.currentTimeMillis();
            if (currentTime - flashStartTime >= FLASH_DURATION) {
                flashCount++;
                flashStartTime = currentTime;

                if (flashCount >= MAX_FLASHES) {
                    isFlashing = false;
                }
            }
        }
    }

    @Override
    public void Draw(Graphics g) {
        List<BufferedImage> currentAnimationFrames;

        if (isDead) {
            currentAnimationFrames = gnomeFrames[deadAnimationRow];
            if (frameIndex >= currentAnimationFrames.size()) {
                frameIndex = currentAnimationFrames.size() - 1;
            }

            BufferedImage currentFrame = currentAnimationFrames.get(frameIndex);
            g.drawImage(currentFrame,
                    (int)(x - refLink.GetGame().GetCamera().getXOffset()),
                    (int)(y - refLink.GetGame().GetCamera().getYOffset()),
                    width, height, null);
            return;
        }

        if (isActive) {
            if (!isAttack) {
                currentAnimationFrames = gnomeFrames[walkAnimationRow];
            } else {
                currentAnimationFrames = gnomeFrames[AttackAnimationRow];
            }
        } else {
            currentAnimationFrames = gnomeFrames[idleAnimationRow];
        }

        if (frameIndex >= currentAnimationFrames.size()) {
            frameIndex = 0;
        }

        BufferedImage currentFrame = currentAnimationFrames.get(frameIndex);
        if (isFlashing) {
            currentFrame = createRedVersion(currentFrame);
        }

        if (faceLeft) {
            g.drawImage(currentFrame,
                    (int)(x - refLink.GetGame().GetCamera().getXOffset() + width), (int)(y - refLink.GetGame().GetCamera().getYOffset()), -width, height, null);
        } else {
            g.drawImage(currentFrame,
                    (int)(x - refLink.GetGame().GetCamera().getXOffset()), (int)(y - refLink.GetGame().GetCamera().getYOffset()), width, height, null);
        }

//        g.setColor(Color.RED);
//        g.drawRect((int)(x + bounds.x - refLink.GetGame().GetCamera().getXOffset()),
//                (int)(y + bounds.y - refLink.GetGame().GetCamera().getYOffset()),
//                bounds.width, bounds.height);

        for (RockProjectile rock : rocks) {
            rock.Draw(g);
        }

    }

    private void startFlashing() {
        isFlashing = true;
        flashStartTime = System.currentTimeMillis();
        flashCount = 0;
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

    //Verifica daca s-a terminat animația de moarte
    public boolean isDeadAnimationFinished() {
        return isDead && frameIndex >= Assets.gnome[deadAnimationRow].size() - 1;
    }

}
