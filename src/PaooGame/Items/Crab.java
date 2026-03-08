package PaooGame.Items;

import java.awt.*;
import java.awt.image.BufferedImage;
import PaooGame.Graphics.Assets;
import PaooGame.RefLinks;

public class Crab extends Enemy {
    private int frameIndex = 0;
    private int frameDelay = 8;
    private int frameCounter = 0;
    private BufferedImage[][] crabFrames;
    private boolean faceLeft = false;

    private int attackDamage = 1;
    private long lastAttackTime = 0;
    private int attackFrameCounter = 0;
    private final long ATTACK_COOLDOWN = 1000;

    private boolean isActive = false;
    private boolean isAttack = false;
    private float activationDistance = 200f;
    private float atackDistance = 30f;
    private int idleAnimationRow = 0;
    private int walkAnimationRow = 1;
    private int deadAnimationRow = 2;

    private int AttackAnimationRow = 3;

    private boolean isFlashing = false;
    private long flashStartTime = 0;
    private final long FLASH_DURATION = 100;
    private int flashCount = 0;
    private final int MAX_FLASHES = 3;

    private boolean isDead = false;
    private long deathTime = 0;
    private int deadAnimationFrames = Assets.crab[deadAnimationRow].length;

    public Crab(RefLinks refLink, float x, float y) {
        super(refLink, x, y, Character.DEFAULT_CREATURE_WIDTH, Character.DEFAULT_CREATURE_HEIGHT);


        crabFrames = Assets.crab;

        ///  Creem hitboxul
        normalBounds.x = 7 * 48/32;
        normalBounds.y = 28 * 48/32;
        normalBounds.width = 28 * 48/32;
        normalBounds.height = 18 * 48/32;
        enemyType = "CRAB";
        bounds = normalBounds;

        speed = 2.0f;
        life = 5;
    }

    // Setează starea de atac a crabului
    public void setAttacking(boolean attacking) {
        this.isAttack = attacking;
    }

    @Override
    public void Update() {
        // Efect de clipire după ce este lovit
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

        // Dacă este mort, doar rulează animația de moarte
        if (isDead) {
            frameCounter++;
            if (frameCounter >= frameDelay) {
                if (frameIndex < deadAnimationFrames - 1) {
                    frameIndex++;
                }
                frameCounter = 0;
            }
            return;
        }

        // Verifică coliziunea cu proiectilele lansate de erou
        Hero hero = refLink.GetHero();
        if (hero == null) return;

        for (int i = 0; i < hero.getBullets().size(); i++) {
            Projectile projectile = hero.getBullets().get(i);
            if (projectile.getBounds().intersects(this.getBounds())) {
                this.takeDamage(1);
                hero.getBullets().remove(i);
                i--;
                if (life <= 0) {
                    die();
                    return;
                }
            }
        }

        // Calculează distanța față de erou pentru activare sau atac
        float playerX = hero.GetX();
        float playerY = hero.GetY();

        float dx = playerX - x;
        float dy = playerY - y;
        float distance = (float)Math.sqrt(dx*dx + dy*dy);

        isActive = distance < activationDistance;
        isAttack = distance < atackDistance;

        // Dacă este activ dar nu atacă, se mișcă spre erou
        if (isActive && !isFlashing) {
            if(!isAttack) {
                if (distance > 0) {
                    /// Vector unitar/Viteza pe diagonala
                    dx /= distance;
                    dy /= distance;
                }

                xMove = dx * speed;
                yMove = dy * speed;

                faceLeft = (dx < 0);

                /// Metoda Move ca si pentru astronaut(respectand coliziuni)
                Move();

                frameCounter++;
                if (frameCounter >= frameDelay) {
                    frameIndex = (frameIndex + 1) % crabFrames[walkAnimationRow].length;
                    frameCounter = 0;
                }
            }else{
                // Dacă este în distanță de atac, oprește mișcarea și aplică damage
                xMove = 0;
                yMove = 0;

                long currentTime = System.currentTimeMillis();
                if (currentTime - lastAttackTime > ATTACK_COOLDOWN) {
                    hero.takeDamage(attackDamage);
                    lastAttackTime = currentTime;
                }

                // Animație de atac
                attackFrameCounter++;
                if (attackFrameCounter >= frameDelay) {
                    frameIndex = (frameIndex + 1) % crabFrames[AttackAnimationRow].length;
                    attackFrameCounter = 0;
                }
            }
        } else {
            // Animație de idle (când nu este activ)
            frameCounter++;
            if (frameCounter >= frameDelay * 2) {
                frameIndex = (frameIndex + 1) % crabFrames[idleAnimationRow].length;
                frameCounter = 0;
            }
        }

    }

    // Activează starea de moarte și oprește mișcarea, resetează animația și adaugă scor
    private void die() {
        isDead = true;
        deathTime = System.currentTimeMillis();
        xMove = 0;
        yMove = 0;
        frameIndex = 0;
        if (refLink.GetGame().playState != null) {
            refLink.GetGame().playState.AddScore("Crab");
        }
    }

    private void startFlashing() {
        isFlashing = true;
        flashStartTime = System.currentTimeMillis();
        flashCount = 0;
    }


    @Override
    public void Draw(Graphics g) {
        BufferedImage currentFrame;

        if (isDead) {
            if (frameIndex < deadAnimationFrames) {
                currentFrame = crabFrames[deadAnimationRow][frameIndex];
                g.drawImage(currentFrame, (int)(x - refLink.GetGame().GetCamera().getXOffset()), (int)(y - refLink.GetGame().GetCamera().getYOffset()), width, height, null);
            }
            return;
        }

        // Selectează cadrul corespunzător în funcție de stare
        if (isActive) {
            if(!isAttack){
                currentFrame = crabFrames[walkAnimationRow][frameIndex];
            } else {
                currentFrame = crabFrames[AttackAnimationRow][frameIndex];
            }
        } else {
            currentFrame = crabFrames[idleAnimationRow][frameIndex];
        }

        if (isFlashing && (flashCount % 2 == 0)) {
            currentFrame = createRedVersion(currentFrame);
        }

        // Desenează sprite-ul pe ecran, oglindit dacă se uită spre stânga
        if (faceLeft) {
            g.drawImage(currentFrame, (int)(x - refLink.GetGame().GetCamera().getXOffset() + width), (int)(y - refLink.GetGame().GetCamera().getYOffset()), -width, height, null);
        } else {
            g.drawImage(currentFrame, (int)(x - refLink.GetGame().GetCamera().getXOffset()), (int)(y - refLink.GetGame().GetCamera().getYOffset()), width, height, null);
        }
    }

    private BufferedImage createRedVersion(BufferedImage original) {
        BufferedImage redImage = new BufferedImage(original.getWidth(), original.getHeight(), BufferedImage.TYPE_INT_ARGB);

        for (int y = 0; y < original.getHeight(); y++) {
            for (int x = 0; x < original.getWidth(); x++) {
                int pixel = original.getRGB(x, y);
                int alpha = (pixel >> 24) & 0xff;
                redImage.setRGB(x, y, (alpha << 24) | (200 << 16) | (50 << 8) | 50);
            }
        }
        return redImage;
    }

    public void takeDamage(int damage) {
        if (damage <= 0 || isFlashing) return;

        life -= damage;
        startFlashing();

        if (life <= 0) {
            isDead();
        }
    }

    // Returnează true dacă animația de moarte s-a încheiat complet
    public boolean isDeadAnimationFinished() {
        return isDead && frameIndex >= deadAnimationFrames - 1;
    }
}