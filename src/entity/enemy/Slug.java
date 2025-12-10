package entity.enemy;

import animation.Animation;
import entity.Entity;
import main.GamePanel;
import animation.AnimationLib;
import particle.ParticleEmitter;

import java.awt.*;
import java.util.Objects;

public class Slug extends Entity {
    boolean attacking = false;
    int attackTimer;

    public Slug(GamePanel gp) {
        super(gp);

        name = "slug";
        direction = "right";

        solidArea = new Rectangle(0, 0, 90, 45);
        getDefaultValues();
    }

    @Override
    protected void getDefaultValues() {
        health = 6;
        speed = 3 + (int)(Math.random()*2);
        gravity = 0.5;
        direction = "left";
        idling = true;

        attackKnockbackY = 3;
        attackKnockbackX = 15;

        attackAreas = new Rectangle[1];

        attackAreas[0] = new Rectangle(0, 0, 50,50);

        animations = new Animation[8];

        animations[0] = AnimationLib.slugIdleRight;
        animations[1] = AnimationLib.slugIdleLeft;

        animations[2] = AnimationLib.slugWalkRight;
        animations[3] = AnimationLib.slugWalkLeft;

        animations[4] = AnimationLib.slugAirRight;
        animations[5] = AnimationLib.slugAirLeft;

        animations[6] = AnimationLib.slugAttackRight;
        animations[7] = AnimationLib.slugAttackLeft;
    }

    public void update() {
        physics();
        movement();
        attack();
    }

    private void movement() {
        if(touchingGround && !attacking) {
            if (gp.player.worldX - worldX > 70) {
                velocityX = speed;
                direction = "right";
                setAnimation("walkRight", true);
            }
            if (gp.player.worldX - worldX < -70) {
                velocityX = -speed;
                direction = "left";
                setAnimation("walkLeft", true);
            }

            if(velocityX == 0) {
                if(Math.abs(gp.player.worldY-worldY) < 55 && attackTimer <= 0) {
                    switch(direction) {
                        case "right" -> setAnimation("attackRight", true);
                        case "left" -> setAnimation("attackLeft", true);
                    }
                    attacking = true;
                    attackTimer = 60;
                } else {
                    switch (direction) {
                        case "right" -> setAnimation("idleRight", false);
                        case "left" -> setAnimation("idleLeft", false);
                    }

                    attackTimer --;
                }
            }
        } else if(!attacking) {
            switch(direction) {
                case "right" -> setAnimation("airRight", true);
                case "left" -> setAnimation("airLeft", true);
            }
        }
    }

    private void physics() {
        velocityY += gravity;

        if(velocityX > 0) {
            velocityX -= 1;
        }
        if(velocityX < 0) {
            velocityX += 1;
        }

        collisionOn = false;
        touchingGround = false;
        touchingCeil = false;
        gp.collisionChecker.checkCollision(this);
        if(!collisionOn && !attacking) {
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
        if(attacking && health > 0) {
            if (frame == 6) {
                gp.collisionChecker.checkAttackEntity(this, 0, gp.player);
            }
            if (frame == 8) {
                attacking = false;
                if (gp.player.worldX > worldX) {
                    direction = "right";
                }
                if (gp.player.worldX < worldX) {
                    direction = "left";
                }
            }
        }
    }

    @Override
    public void hurt(Entity source) {
        super.hurt(source);
        attacking = false;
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
                        2, 20, true, true, 1, -45, 45, 10, 0.5f, "entityDeath",
                        AnimationLib.slugEye);
            }
            case "left" -> {
                new ParticleEmitter(gp, worldX, worldY,
                        100, 20, true, true, 1, 180, 90, 10, 0.5f, "entityDeath",
                        AnimationLib.slugParticle);
                new ParticleEmitter(gp, worldX, worldY,
                        2, 20, true, true, 1, 225, 45, 10, 0.5f, "entityDeath",
                        AnimationLib.slugEye);
            }
        }
    }
}
