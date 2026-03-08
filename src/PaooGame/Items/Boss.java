package PaooGame.Items;

import PaooGame.Graphics.Assets;
import PaooGame.RefLinks;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.List;

public class Boss extends Enemy {
    private int frameIndex = 0;             // Indexul frame-ului curent pentru animații
    private int frameDelay = 8;             // Delay între cadrele animației
    private int frameCounter = 0;           // Contor pentru frame-uri
    private List<BufferedImage>[] bossFrames;  // Liste de cadre pentru diferite animații
    private boolean faceLeft = false;       // Direcția în care privește boss-ul

    private boolean isFlashing = false;     // Flag pentru efectul de flashing când primește damage
    private long flashStartTime = 0;
    private final long FLASH_DURATION = 100; // Durata unui flash în milisecunde
    private int flashCount = 0;
    private final int MAX_FLASHES = 3;

    private int attackDamage = 3;
    private long lastAttackTime = 0;

    private float dashSpeed = 7.0f;         // Viteza de dash
    private float dashDx = 0, dashDy = 0;   // Direcția dash-ului

    // Stările posibile ale boss-ului
    private enum BossState { IDLE, PREPARE_DASH, DASHING, COOLDOWN, DEAD }
    private BossState currentState = BossState.IDLE;

    private long stateStartTime;            // Timpul când a intrat în starea curentă
    private final long PREPARE_DURATION = 500;
    private final long DASH_DURATION = 500;
    private BufferedImage dashFinalFrame = null; // Frame-ul final de dash

    private boolean isDead = false;
    private long deathTime = 0;

    private float activationDistance = 450f; // Distanța de la care se activează boss-ul
    private int idleAnimationRow = 0;
    private int dashAnimationRow = 1;
    private int attackAnimationRow = 2;
    private int deadAnimationRow = 3;

    // Constructorul boss-ului
    public Boss(RefLinks refLink, float x, float y) {
        super(refLink, x, y, 350, 350);
        bossFrames = Assets.boss;

        // Setarea dimensiunilor coliziunii
        normalBounds.x = (25 * 350)/100;
        normalBounds.y = (24 * 350)/100;
        normalBounds.width = (48 * 350)/100;
        normalBounds.height = (46 * 350)/100;
        enemyType = "BOSS";
        bounds = normalBounds;

        speed = 1.0f;
        life = 50;
    }

    @Override
    public void Update() {
        Hero hero = refLink.GetHero();
        if (hero == null) return;

        // Calcul distanță față de jucător
        float playerX = hero.GetX();
        float playerY = hero.GetY();

        float dx = playerX - x;
        float dy = playerY - y;
        float distance = (float) Math.sqrt(dx * dx + dy * dy);
        long now = System.currentTimeMillis();

        // Dacă viața boss-ului a ajuns la 0, trece în stare de moarte
        if (life <= 0 && !isDead) {
            isDead = true;
            currentState = BossState.DEAD;
            deathTime = now;
            xMove = 0;
            yMove = 0;
            refLink.GetGame().playState.AddScore("Golem");
            return;
        }

        // Logica pentru fiecare stare a boss-ului
        switch (currentState) {
            case IDLE:
                xMove = yMove = 0;
                // Dacă jucătorul este aproape, începe pregătirea dash-ului
                if (distance < activationDistance) {
                    currentState = BossState.PREPARE_DASH;
                    stateStartTime = now;
                    frameIndex = 0;
                    frameCounter = 0;

                    // Calcul direcție dash spre jucător
                    float bossCenterX = x + bounds.x + bounds.width / 2;
                    float bossCenterY = y + bounds.y + bounds.height / 2;

                    float playerCenterX = playerX + hero.bounds.x + hero.bounds.width / 2;
                    float playerCenterY = playerY + hero.bounds.y + hero.bounds.height / 2;

                    dashDx = playerCenterX - bossCenterX;
                    dashDy = playerCenterY - bossCenterY;
                    float length = (float)Math.sqrt(dashDx * dashDx + dashDy * dashDy);
                    dashDx /= length;
                    dashDy /= length;
                    faceLeft = dashDx < 0;
                }
                break;

            case PREPARE_DASH:
                xMove = yMove = 0;

                // Animație de pregătire dash
                frameDelay = 16;
                frameCounter++;
                if (frameCounter >= frameDelay) {
                    frameIndex++;
                    frameCounter = 0;
                }

                // După terminarea animației, începe dash-ul
                if (frameIndex >= bossFrames[dashAnimationRow].size()) {
                    frameIndex = bossFrames[dashAnimationRow].size() - 1;
                    dashFinalFrame = bossFrames[dashAnimationRow].get(frameIndex);
                    currentState = BossState.DASHING;
                    stateStartTime = System.currentTimeMillis();
                }
                break;

            case DASHING:
                // Se mișcă rapid în direcția calculată
                xMove = dashDx * dashSpeed;
                yMove = dashDy * dashSpeed;

                // Atacă dacă îl atinge pe jucător
                if (getBounds().intersects(hero.getBounds()) && now - lastAttackTime > 1000) {
                    hero.takeDamage(attackDamage * 2);
                    lastAttackTime = now;
                }

                // După un timp, trece în cooldown
                if (now - stateStartTime > DASH_DURATION) {
                    currentState = BossState.COOLDOWN;
                    stateStartTime = now;
                }
                break;

            case COOLDOWN:
                // Pauză între dash-uri
                xMove = 0;
                yMove = 0;
                if (now - stateStartTime > 1000) {
                    currentState = BossState.IDLE;
                    frameIndex = 0;
                }
                break;

            case DEAD:
                // Animația de moarte
                xMove = 0;
                yMove = 0;
                frameDelay = 15;
                frameCounter++;
                if (frameCounter >= frameDelay) {
                    if (frameIndex < bossFrames[deadAnimationRow].size() - 1) {
                        frameIndex++;
                    }
                    frameCounter = 0;
                }
                break;
        }

        // Aplică mișcarea
        Move();

        // Verifică dacă boss-ul a fost lovit de un glonț
        for (int i = 0; i < hero.getBullets().size(); i++) {
            Projectile projectile = hero.getBullets().get(i);
            if (projectile.getBounds().intersects(this.getBounds())) {
                this.takeDamage(1);
                startFlashing();
                hero.getBullets().remove(i);
                i--;
            }
        }

        // Efect de flashing (clipire roșie)
        if (isFlashing && now - flashStartTime >= FLASH_DURATION) {
            flashCount++;
            flashStartTime = now;
            if (flashCount >= MAX_FLASHES) {
                isFlashing = false;
            }
        }

        // Actualizează animația dacă nu e în stare DEAD
        if (currentState != BossState.DEAD && ++frameCounter >= frameDelay) {
            frameIndex = (frameIndex + 1) % getCurrentAnimation().size();
            frameCounter = 0;
        }
    }

    @Override
    public void Draw(Graphics g) {
        BufferedImage currentFrame;

        if (isDead) {
            // Desenează animația de moarte
            List<BufferedImage> deathFrames = bossFrames[deadAnimationRow];
            if (frameIndex < deathFrames.size()) {
                currentFrame = deathFrames.get(frameIndex);
            } else {
                currentFrame = deathFrames.get(deathFrames.size() - 1);
            }
            g.drawImage(currentFrame,
                    (int)(x - refLink.GetGame().GetCamera().getXOffset()),
                    (int)(y - refLink.GetGame().GetCamera().getYOffset()),
                    width, height, null);
            return;
        }

        // Alege cadrul curent în funcție de starea boss-ului
        if (currentState == BossState.DASHING && dashFinalFrame != null) {
            currentFrame = dashFinalFrame;
        } else {
            List<BufferedImage> currentAnimationFrames = getCurrentAnimation();
            if (frameIndex >= currentAnimationFrames.size()) {
                frameIndex = 0;
            }
            currentFrame = currentAnimationFrames.get(frameIndex);
        }

        // Aplică efectul de damage (roșu)
        if (isFlashing) {
            currentFrame = createRedVersion(currentFrame);
        }

        // Desenează imaginea (întoarsă dacă se uită la stânga)
        if (faceLeft) {
            g.drawImage(currentFrame,
                    (int)(x - refLink.GetGame().GetCamera().getXOffset() + width),
                    (int)(y - refLink.GetGame().GetCamera().getYOffset()),
                    -width, height, null);
        } else {
            g.drawImage(currentFrame,
                    (int)(x - refLink.GetGame().GetCamera().getXOffset()),
                    (int)(y - refLink.GetGame().GetCamera().getYOffset()),
                    width, height, null);
        }
    }

    // Returnează animația corespunzătoare stării curente
    private List<BufferedImage> getCurrentAnimation() {
        switch (currentState) {
            case PREPARE_DASH:
                return bossFrames[attackAnimationRow];
            case DASHING:
                return bossFrames[dashAnimationRow];
            case COOLDOWN:
            case IDLE:
                return bossFrames[idleAnimationRow];
            case DEAD:
                return bossFrames[deadAnimationRow];
            default:
                return bossFrames[idleAnimationRow];
        }
    }

    // Începe efectul de flashing (damage primit)
    private void startFlashing() {
        isFlashing = true;
        flashStartTime = System.currentTimeMillis();
        flashCount = 0;
    }

    // Creează o versiune roșie a imaginii pentru efectul de damage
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

    // Verifică dacă animația de moarte s-a terminat
    public boolean isDeadAnimationFinished() {
        return isDead && frameIndex >= bossFrames[deadAnimationRow].size() - 1;
    }
}
