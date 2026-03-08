package PaooGame.Items;

import PaooGame.Graphics.Assets;
import PaooGame.RefLinks;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.List;

public class Golem extends Enemy {
    private int frameIndex = 0;
    private int frameDelay = 8;
    private int frameCounter = 0;
    private List<BufferedImage>[] golemFrames;
    private boolean faceLeft = false;

    //efect de damage
    private boolean isFlashing = false;
    private long flashStartTime = 0;
    private final long FLASH_DURATION = 100; //0.2 secunde
    private int flashCount = 0;
    private final int MAX_FLASHES = 3;

    private int attackDamage = 2;
    private long lastAttackTime = 0;
    private int attackFrameCounter = 0;
    private final long ATTACK_COOLDOWN = 500;

    // variabile de comportament
    private boolean isActive = false;
    private boolean isAttack = false;
    private boolean isDead = false;
    private boolean exploded = false;
    private long deathTime = 0;
    private final long EXPLOSION_DELAY = 500;
    private float activationDistance = 500f;
    private int idleAnimationRow = 0; // Row for idle animation
    private int AttackAnimationRow = 1;
    private int deadAnimationRow = 2;

    private int explosionFrame = 0;
    private int explosionTick = 0;
    private int explosionSpeed = 3;
    private boolean explosionDamageApplied = false;
    private int explosionDamage = 3;
    private float explosionRadius = 100f;

    public Golem(RefLinks refLink, float x, float y) {
        super(refLink, x, y, 200, 200);

        golemFrames = Assets.golem;

        normalBounds.x = 25 * 2;
        normalBounds.y = 24 * 2;
        normalBounds.width = 48 * 2;
        normalBounds.height = 46 * 2;
        enemyType = "GOLEM";
        bounds = normalBounds;

        speed = 1.0f;
        life = 10;
    }

    public void setAttacking(boolean attacking) {
        this.isAttack = attacking;
    }

    @Override
    public void Update() {
        Hero hero = refLink.GetHero();
        if (hero == null) return;

        if (isDead) {
            xMove = 0;
            yMove = 0;
            if (!exploded && System.currentTimeMillis() - deathTime >= EXPLOSION_DELAY) {
                exploded = true;
                if (!explosionDamageApplied) {
                    float heroX = hero.GetX() + hero.GetWidth() / 2f;
                    float heroY = hero.GetY() + hero.GetHeight() / 2f;
                    float centerX = x + width / 2f;
                    float centerY = y + height / 2f;

                    float distX = heroX - centerX;
                    float distY = heroY - centerY;
                    float distance = (float) Math.sqrt(distX * distX + distY * distY);

                    if (distance <= explosionRadius) {
                        hero.takeDamage(explosionDamage);
                    }
                    explosionDamageApplied = true;
                }
            }
            return;
        }

        float playerX = hero.GetX();
        float playerY = hero.GetY();

        float dx = playerX - x;
        float dy = playerY - y;
        float distance = (float)Math.sqrt(dx*dx + dy*dy);


        isActive = distance < activationDistance;

        if (isActive) {
            if(!isAttack) {
                if (distance > 0) {
                    /// Vector unitar/Viteza pe diagonala
                    dx /= distance;
                    dy /= distance;
                }

                xMove = dx * speed;
                yMove = dy * speed;

                faceLeft = (dx < 0);

                /// Metoda Move ca si pentru astronaut(respectand coleziuni)
                Move();

                frameCounter++;
                if (frameCounter >= frameDelay) {
                    /// Animatie mers
                    frameIndex = (frameIndex + 1) % golemFrames[idleAnimationRow].size();
                    frameCounter = 0;
                }
            }else{
                xMove = 0;
                yMove = 0;
                /// Animatie Atack

                attackFrameCounter++;
                if (attackFrameCounter >= frameDelay) {
                    frameIndex = (frameIndex + 1) % golemFrames[AttackAnimationRow].size();
                    attackFrameCounter = 0;

                    // Verifică dacă am ajuns la ultima frame din animația de atac
                    if (frameIndex == golemFrames[AttackAnimationRow].size() - 1) {
                        long currentTime = System.currentTimeMillis();
                        if (currentTime - lastAttackTime > ATTACK_COOLDOWN) {
                            hero.takeDamage(attackDamage);
                            lastAttackTime = currentTime;
                        }
                    }
                }
            }
        } else {
            ///  Sta pe loc relaxat
            frameCounter++;
            if (frameCounter >= frameDelay * 2) {
                frameIndex = (frameIndex + 1) % golemFrames[idleAnimationRow].size();
                frameCounter = 0;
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


        if (life <= 0) {
            isDead = true;
            deathTime = System.currentTimeMillis();
            xMove = 0;
            yMove = 0;
            if (refLink.GetGame().playState != null) {
                refLink.GetGame().playState.AddScore("Golem");
            }
            return;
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
            if (explosionFrame < Assets.explosion.length) {
                g.drawImage(Assets.explosion[explosionFrame],
                        (int)(x - refLink.GetGame().GetCamera().getXOffset()),
                        (int)(y - refLink.GetGame().GetCamera().getYOffset()),
                        width, height,
                        null);

                explosionTick++;
                if (explosionTick >= explosionSpeed) {
                    explosionTick = 0;
                    explosionFrame++;
                }
            }
            return;
        }

        if (isActive) {
            if (!isAttack) {
                currentAnimationFrames = golemFrames[idleAnimationRow];
            } else {
                currentAnimationFrames = golemFrames[AttackAnimationRow];
            }
        } else {
            currentAnimationFrames = golemFrames[idleAnimationRow];
        }

        // Evită IndexOutOfBounds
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
    }

    public boolean isExplosionFinished() {
        return isDead && explosionFrame >= Assets.explosion.length;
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
}
