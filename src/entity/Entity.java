package entity;


import animation.Animation;
import main.GamePanel;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.Objects;

public abstract class Entity {
    public GamePanel gp;

    public BufferedImage sprite;
    public String currentAnimationName;
    public int currentAnimationIndex;

    public int health;
    public int iFrames;
    public int stunFrames;
    public boolean alive = true;

    public int worldX;
    public int worldY;
    public double velocityX, velocityY;
    public double gravity;
    public int speed;

    public String name;
    public Animation[] animations;
    public String direction;
    public boolean idling;

    public Rectangle[] attackAreas;
    public int attackKnockbackY;
    public int attackKnockbackX;

    public int frameCounter = 0;
    public int frame = 0;

    public Rectangle solidArea;
    public Boolean collisionOn = false;
    public Boolean touchingGround = false;
    public Boolean touchingCeil = false;

    public Entity(GamePanel gp){
        this.gp = gp;
    }

    protected abstract void getDefaultValues();

    public void setAnimation(String name, boolean reset) {
        if(!Objects.equals(currentAnimationName, name) && reset) {
            frame = 0;
        }
        currentAnimationName = name;
    }

    public void draw(Graphics2D g2) {
        playAnimation();
    }

    public void playAnimation() {
        iFrames --;
        if(!Objects.equals(animations[currentAnimationIndex].name, currentAnimationName)) {
            for (int i = 0; i < animations.length; i++) {
                if (Objects.equals(animations[i].name, currentAnimationName)) {
                    currentAnimationIndex = i;
                }
            }
        }

        frame = Math.min(frame, animations[currentAnimationIndex].frames.length-1);
        sprite = animations[currentAnimationIndex].frames[frame];

        frameCounter++;
        if (frameCounter > 60/animations[currentAnimationIndex].fps) {
            if (frame >= animations[currentAnimationIndex].frames.length-1) {
                if(animations[currentAnimationIndex].loop) {
                    frame = 0;
                }else {
                    frame = animations[currentAnimationIndex].frames.length-1;
                }
            } else {
                frame++;
            }
            frameCounter = 0;
        }
    }

    public abstract void update();

    public abstract int[] attackCalc();

    public void hurt(Entity source) {
        if(alive && iFrames <= 0) {
            int[] attack = source.attackCalc();

            velocityY = -attack[2];
            switch (source.direction) {
                case "right" -> velocityX = attack[1];
                case "left" -> velocityX = -attack[1];
            }

            health -= attack[0];

            if (health <= 0) {
                die(source);
            }

            iFrames = 10;
        }
    }

    public void die(Entity source) {
        alive = false;
    };
}
