package PaooGame.Items;

import PaooGame.RefLinks;
import java.awt.*;

public abstract class Enemy extends Character {
    protected boolean isAttacking = false;
    protected String enemyType;

    public Enemy(RefLinks refLink, float x, float y, int width, int height) {
        super(refLink, x, y, width, height);
    }

    public abstract void Update();

    public abstract void Draw(Graphics g);

    public int getHealth() {
        return life;
    }

    public void setHealth(int health) {
        this.life = health;
    }

    public void setAttacking(boolean attacking) {
        this.isAttacking = attacking;
    }

    public void takeDamage(int damage) {
        life -= damage;
        if (life < 0) life = 0;
    }
}