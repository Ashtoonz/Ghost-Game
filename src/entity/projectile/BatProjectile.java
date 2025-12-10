package entity.projectile;

import animation.Animation;
import animation.AnimationLib;
import entity.Entity;
import main.GamePanel;
import particle.ParticleEmitter;

import java.awt.*;

public class BatProjectile extends Entity {
    Entity owner;

    public BatProjectile(GamePanel gp, Entity pOwner, double pVelocityX, double pVelocityY) {
        super(gp);
        velocityX = pVelocityX;
        velocityY = pVelocityY;
        if(velocityX < 0) {
            direction = "left";
        } else {
            direction = "right";
        }
        owner = pOwner;

        getDefaultValues();
    }

    @Override
    protected void getDefaultValues() {
        gravity = 0.08;
        solidArea = new Rectangle(0,0,14,7);

        attackAreas = new Rectangle[1];

        attackAreas[0] = new Rectangle(0,0,14,7);

        animations = new Animation[1];

        animations[0] = AnimationLib.batProjectile;
    }

    @Override
    public void update() {
        if(alive) {
            setAnimation("idle", true);
            new ParticleEmitter(gp, worldX, worldY, 0.1, 0, true, true,
                    1, 0, 0, 0, 2, "entityDeath",
                    AnimationLib.slugParticle);
            physics();
        }
    }

    private void physics() {
        velocityY += gravity;

        collisionOn = false;
        touchingGround = false;
        touchingCeil = false;
        gp.collisionChecker.checkCollision(this);
        gp.collisionChecker.checkProjectileAttackEntity(this, gp.player);

        if(!collisionOn) {
            worldX += (int) velocityX;
        } else {
            velocityX = 0;
            die(null);
        }
        if(!touchingGround && !touchingCeil) {
            worldY += (int) velocityY;
        } else {
            velocityY = 0;
            die(null);
        }
    }

    @Override
    public int[] attackCalc() {
        return owner.attackCalc();
    }

    @Override
    public void die(Entity source) {
        super.die(source);
        new ParticleEmitter(gp, worldX, worldY-10,
                50, 5, true, true, 1, -90+velocityX*10, 90, 10, 1f, "entityDeath",
                AnimationLib.slugParticle);
    }

    @Override
    public void draw(Graphics2D g2) {
        super.draw(g2);
        if(alive) {
            g2.drawImage(sprite, worldX + gp.player.screenX - gp.player.worldX - animations[currentAnimationIndex].frames[frame].getWidth() / 2, worldY + gp.player.screenY - gp.player.worldY - animations[currentAnimationIndex].frames[frame].getHeight() / 2, null);
        }
    }
}
