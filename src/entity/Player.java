package entity;

import animation.Animation;
import animation.AnimationLib;
import main.GamePanel;
import main.KeyHandler;
import main.MouseHandler;
import particle.ParticleEmitter;

import java.awt.*;

public class Player extends Entity{
    KeyHandler keyH;
    MouseHandler mouseH;

    public int screenX;
    public int screenY;

    double jumpStrength = 15;

    double dashCooldown = 0.6;
    double dashTimer = 0;
    double dashSpeed = 30;
    boolean dashed = false;
    boolean attacking = false;
    boolean leftClicked = false;
    int attackCooldown = 60;
    int comboCooldown = 10;
    int combo = 0;
    int comboTimer;

    public Player(GamePanel gp, KeyHandler keyH, MouseHandler mouseH) {
        super(gp);
        this.keyH = keyH;
        this.mouseH = mouseH;

        solidArea = new Rectangle(0, 0, 90, 150);

        getDefaultValues();
    }

    protected void getDefaultValues() {
        health = 3;

        worldX = 1000;
        worldY = 200;
        speed = 6;
        gravity = 0.5;
        direction = "left";
        idling = true;

        attackAreas = new Rectangle[3];
        attackKnockbackY = 5;
        attackKnockbackX = 10;

        attackAreas[0] = new Rectangle(0, 0, 100, 100);
        attackAreas[1] = new Rectangle(0, 0, 100, 150);
        attackAreas[2] = new Rectangle(0, 0, 100, 75);

        animations = new Animation[16];

        animations[0] = AnimationLib.playerWalkRight;
        animations[1] = AnimationLib.playerWalkLeft;

        animations[2] = AnimationLib.playerIdleRight;
        animations[3] = AnimationLib.playerIdleLeft;

        animations[4] = AnimationLib.playerDashRight;
        animations[5] = AnimationLib.playerDashLeft;

        animations[6] = AnimationLib.playerHorizontalAttackRight;
        animations[7] = AnimationLib.playerHorizontalAttackLeft;

        animations[8] = AnimationLib.playerVerticalAttackRight;
        animations[9] = AnimationLib.playerVerticalAttackLeft;

        animations[10] = AnimationLib.playerStabAttackRight;
        animations[11] = AnimationLib.playerStabAttackLeft;

        animations[12] = AnimationLib.playerStunRight;
        animations[13] = AnimationLib.playerStunLeft;

        animations[14] = AnimationLib.playerDeathRight;
        animations[15] = AnimationLib.playerDeathLeft;
    }

    public void update() {
        screenX =  gp.window.getWidth()/2;
        screenY =  gp.window.getHeight()/2;

        stunFrames --;

        if(alive) {
            if (stunFrames <= 0) {
                movement();
                attacking();
            }
        } else {
            switch (direction) {
                case "right" -> setAnimation("deathRight", false);
                case "left" -> setAnimation("deathLeft", false);
            }
            if(frame == 16 && health == 0) {
                health = -1;
                new ParticleEmitter(gp, worldX, worldY, 200, 20, true, true, 1,
                        0, 360, 10, 3, "entityDeath", AnimationLib.playerDeathParticle);
            }
        }

        physics();
    }

    private void attacking() {
        if(mouseH.leftDown && stunFrames <= 0) {
            if(!leftClicked) {
                if(combo <= 2 && comboTimer <= attackCooldown-comboCooldown) {
                    for (int i = 0; i < gp.enemies.length; i++) {
                        if(gp.enemies[i] != null) {
                            gp.collisionChecker.checkAttackEntity(this,combo,gp.enemies[i]);
                        }
                    }
                }
                if(combo == 0) {
                    switch (direction) {
                        case "right" -> {
                            setAnimation("horizontalAttackRight", true);
                            velocityX = 10;
                        }
                        case "left" -> {
                            setAnimation("horizontalAttackLeft", true);
                            velocityX = -10;
                        }
                    }
                    combo = 1;
                    comboTimer = attackCooldown;
                    attacking = true;
                }
                else if(combo == 1 && comboTimer <= attackCooldown-comboCooldown) {
                    switch (direction) {
                        case "right" -> {
                            setAnimation("verticalAttackRight", true);
                            velocityX = 10;
                        }
                        case "left" -> {
                            setAnimation("verticalAttackLeft", true);
                            velocityX = -10;
                        }
                    }
                    combo = 2;
                    comboTimer = attackCooldown;
                    attacking = true;
                }
                else if(combo == 2 && comboTimer <= attackCooldown-comboCooldown) {
                    switch (direction) {
                        case "right" -> {
                            setAnimation("stabAttackRight", true);
                            velocityX = 20;
                        }
                        case "left" -> {
                            setAnimation("stabAttackLeft", true);
                            velocityX = -20;
                        }
                    }
                    combo = 3;
                    comboTimer = attackCooldown;
                    attacking = true;
                }
            }
            leftClicked = true;
        } else {
            leftClicked = false;
        }

        comboTimer --;
        if(comboTimer <= 0) {
            combo = 0;
            attacking = false;
        }
    }

    private void movement() {
        if(keyH.spacePressed) {
            if(!dashed && dashTimer <= 0) {
                switch (direction) {
                    case "right" -> {
                        setAnimation("dashRight", true);
                        velocityX = dashSpeed;
                    }
                    case "left" -> {
                        setAnimation("dashLeft", true);
                        velocityX = -dashSpeed;
                    }
                }
                dashed = true;
                dashTimer = 60*dashCooldown;
                iFrames = 30;

                attacking = false;
                combo = 3;
            }
        } else {
            dashed = false;
        }
        dashTimer --;

        if((keyH.sPressed || keyH.wPressed || keyH.dPressed || keyH.aPressed) && !attacking) {
            if(keyH.aPressed) {
                direction = "left";
                if(velocityX >= -speed) {
                    setAnimation("walkLeft", false);
                    velocityX = -speed;
                }
            }
            if(keyH.dPressed) {
                direction = "right";
                if(velocityX <= speed) {
                    setAnimation("walkRight", false);
                    velocityX = speed;
                }
            }
        }

        if(velocityX == 0 && !attacking) {
            switch (direction) {
                case "right" -> setAnimation("idleRight", false);
                case "left" -> setAnimation("idleLeft", false);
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

        if(touchingGround && keyH.wPressed) {
            velocityY = -jumpStrength;
        }
    }

    public void draw(Graphics2D g2) {
        super.draw(g2);

        g2.drawImage(sprite, screenX-animations[currentAnimationIndex].frames[frame].getWidth()/2, screenY-animations[currentAnimationIndex].frames[frame].getHeight()/2, null);
    }

    @Override
    public int[] attackCalc() {
        int[] calc = new int[3];
        calc[0] = 1;
        calc[2] = attackKnockbackY;
        if(combo == 2) {
            calc[1] = attackKnockbackX+10;

            return calc;
        }
        calc[1] = attackKnockbackX;

        return calc;
    }

    @Override
    public void hurt(Entity source) {
        super.hurt(source);
        if(alive) {
            stunFrames = 30;
            switch (source.direction) {
                case "right" -> {
                    setAnimation("stunLeft", true);
                    direction = "left";
                }
                case "left" -> {
                    setAnimation("stunRight", true);
                    direction = "right";
                }
            }
        }
    }
}
