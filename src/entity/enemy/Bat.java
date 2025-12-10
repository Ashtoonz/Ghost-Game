package entity.enemy;

import animation.Animation;
import animation.AnimationLib;
import entity.Entity;
import entity.projectile.BatProjectile;
import main.GamePanel;
import particle.ParticleEmitter;

import java.awt.*;

public class Bat extends Entity {
    boolean tracking = false;
    int attackCooldownMin = 400;
    int attackCooldownMax = 600;
    boolean attacking = false;
    int attackTimer;

    public Bat(GamePanel gp) {
        super(gp);

        name = "bat";
        direction = "right";

        solidArea = new Rectangle(0, 0, 65, 150);
        getDefaultValues();
    }

    @Override
    protected void getDefaultValues() {
        health = 6;
        speed = 3 + (int)(Math.random()*2);
        gravity = 0;
        direction = "left";
        idling = true;

        attackKnockbackY = 3;
        attackKnockbackX = 15;

        attackAreas = new Rectangle[1];

        attackAreas[0] = new Rectangle(0, 0, 50,50);

        animations = new Animation[4];

        attackTimer = (int) (attackCooldownMin+((attackCooldownMax-attackCooldownMin)*Math.random()));

        animations[0] = AnimationLib.batIdleRight;
        animations[1] = AnimationLib.batIdleLeft;

        animations[2] = AnimationLib.batAttackRight;
        animations[3] = AnimationLib.batAttackLeft;
    }

    public void update() {
        if(alive) {
            physics();
            if (!attacking) {
                movement();
            }
            attack();
        }
    }

    private void movement() {
        if(!tracking) {
            if (gp.player.worldX - worldX > 700) {
                velocityX = speed;
            }
            if (gp.player.worldX - worldX < -700) {
                velocityX = -speed;
            }
            if (gp.player.worldY - worldY > 400) {
                velocityY = speed;
            }
            if (gp.player.worldY - worldY < 395) {
                velocityY = -speed;
            }
        }
        if(attackTimer <= 0 && Math.abs(worldX-gp.player.worldX) < 1000) {
            if (gp.player.worldY - worldY > 0) {
                velocityY = (double) Math.abs(gp.player.worldY - worldY) /20;
            }
            if (gp.player.worldY - worldY < 0) {
                velocityY = -(double) Math.abs(gp.player.worldY - worldY) /20;
            }
            if (gp.player.worldX - worldX < -400) {
                velocityX = -(double) Math.abs(gp.player.worldX - worldX) /20;
            }
            if (gp.player.worldX - worldX > 400) {
                velocityX = (double) Math.abs(gp.player.worldX - worldX) /20;
            }

            tracking = true;

            if(Math.abs(velocityX) < 3 && Math.abs(velocityY) < 3) {
                attacking = true;
            }
        }
        if(!attacking) {
            if (gp.player.worldX - worldX > 0) {
                direction = "right";
                setAnimation("idleRight", true);
            }
            if (gp.player.worldX - worldX < 0) {
                direction = "left";
                setAnimation("idleLeft", true);
            }
        }
    }

    private void physics() {
        if(velocityX > 0) {
            velocityX -= 1;
        }
        if(velocityX < 0) {
            velocityX += 1;
        }
        if(velocityY > 0) {
            velocityY -= 1;
        }
        if(velocityY < 0) {
            velocityY += 1;
        }

        collisionOn = false;
        touchingGround = false;
        touchingCeil = false;
        gp.collisionChecker.checkCollision(this);
        if(!collisionOn) {
            worldX += (int) velocityX;
        } else {
            velocityX = 0;
        }
        if(!touchingGround && !touchingCeil) {
            worldY += (int) velocityY;
        } else {
            velocityY = 0;
        }
    }

    private void attack() {
        attackTimer --;
        if(attacking) {
            switch (direction) {
                case "right" -> setAnimation("attackRight", true);
                case "left" -> setAnimation("attackLeft", true);
            }
            if(frame == 7) {
                switch (direction) {
                    case "right" -> {
                        gp.entityManager.summonEnemy(new BatProjectile(gp, this, 10, 0), worldX, worldY-30);
                        velocityX = -10;
                    }
                    case "left" -> {
                        gp.entityManager.summonEnemy(new BatProjectile(gp, this, -10, 0), worldX, worldY - 30);
                        velocityX = 10;
                    }
                }
                frame = 8;
            }
            if(frame == 11) {
                attackTimer = (int) (attackCooldownMin+((attackCooldownMax-attackCooldownMin)*Math.random()));
                attacking = false;
                tracking = false;
            }
        }
    }

    @Override
    public void hurt(Entity source) {
        super.hurt(source);
        tracking = false;
        attackTimer = 0;
    }

    @Override
    public void draw(Graphics2D g2) {
        super.draw(g2);

        if(alive) {
            g2.drawImage(sprite, worldX + gp.player.screenX - gp.player.worldX - animations[currentAnimationIndex].frames[frame].getWidth() / 2, worldY + gp.player.screenY - gp.player.worldY - animations[currentAnimationIndex].frames[frame].getHeight() / 2, null);
        }
    }

    @Override
    public int[] attackCalc() {
        int[] calc = new int[3];
        calc[0] = 1;
        calc[1] = attackKnockbackX;
        calc[2] = attackKnockbackY;

        return calc;
    }

    @Override
    public void die(Entity source) {
        super.die(source);

        switch (source.direction) {
            case "right" -> {
                new ParticleEmitter(gp, worldX, worldY,
                        100, 20, true, true, 1, 0, 90, 10, 0.5f, "entityDeath",
                        AnimationLib.slugParticle);
                new ParticleEmitter(gp, worldX, worldY,
                        1, 20, true, true, 1, -45, 45, 10, 0.5f, "entityDeath",
                        AnimationLib.slugEye);
            }
            case "left" -> {
                new ParticleEmitter(gp, worldX, worldY,
                        100, 20, true, true, 1, 180, 90, 10, 0.5f, "entityDeath",
                        AnimationLib.slugParticle);
                new ParticleEmitter(gp, worldX, worldY,
                        1, 20, true, true, 1, 225, 45, 10, 0.5f, "entityDeath",
                        AnimationLib.slugEye);
            }
        }
    }
}
