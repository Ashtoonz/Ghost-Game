package particle;

import animation.Animation;
import entity.Entity;
import main.GamePanel;

import java.awt.*;
import java.util.Objects;

public class Particle extends Entity {
    GamePanel gp;

    boolean collidable;
    boolean collided;

    int lifetimeFrames;

    String customType;

    Animation animation;

    public Particle(GamePanel gp, Animation animation, int worldX, int worldY, double velocityX, double velocityY, boolean collisionOn, int gravity, float lifetimeSeconds,String customType) {
        super(gp);
        this.gp =  gp;
        this.animation = animation;
        this.worldX = worldX;
        this.worldY = worldY;
        this.velocityX = velocityX;
        this.velocityY = velocityY;
        this.gravity = gravity;
        this.collidable = collisionOn;
        this.customType = customType;
        this.lifetimeFrames = (int) (lifetimeSeconds * gp.FPS);

        getDefaultValues();
    }

    public void update() {
        if(Objects.equals(customType, "entityDeath")) {
            slugParticle();
        }
        if(Objects.equals(customType, "default")) {
            defaultParticle();
        }
    }

    void defaultParticle() {
        setAnimation(animations[0].name,true);
        lifetimeFrames = Math.max(0, lifetimeFrames-1);
        if(collidable) {
            gp.collisionChecker.checkCollision(this);
            if(collisionOn || touchingGround || touchingCeil) {
                collided = true;
            }
        }

        if(!collided) {
            velocityY += gravity;

            worldY += velocityY;
            worldX += velocityX;
        }
    }

    void slugParticle() {
        setAnimation(animations[0].name,true);
        if(collidable) {
            gp.collisionChecker.checkCollision(this);
            if(collisionOn || touchingGround || touchingCeil) {
                collided = true;
            }
        }

        if(!collided) {
            velocityY += gravity;
            frame = 0;

            worldY += velocityY;
            worldX += velocityX;
        } else {
            lifetimeFrames = Math.max(0, lifetimeFrames-1);
        }
    }

    @Override
    public int[] attackCalc() {
        return null;
    }

    @Override
    protected void getDefaultValues() {
        solidArea = new Rectangle(0, 0, 10, 10);

        animations = new Animation[1];

        animations[0] = animation;
    }

    @Override
    public void draw(Graphics2D g2) {
        super.draw(g2);
        if(lifetimeFrames != 0) {
            g2.drawImage(sprite, worldX + gp.player.screenX - gp.player.worldX, worldY + gp.player.screenY - gp.player.worldY, null);
        }
    }
}
