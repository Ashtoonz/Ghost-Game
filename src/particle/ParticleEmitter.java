package particle;

import animation.Animation;
import main.GamePanel;

import java.util.Arrays;

public class ParticleEmitter {
    GamePanel gp;

    int worldX;
    int worldY;

    double rate;
    int speed;
    int gravity;
    double angle;
    float lifetimeSeconds;
    double coneSize;
    float variation;

    boolean burst;
    boolean collisionOn;

    String customType;

    Animation animation;

    public ParticleEmitter(GamePanel gp, int worldX, int worldY, double rate, int speed, boolean burst, boolean collisionOn, int gravity, double angle, double coneSize, float variation, float lifetimeSeconds, String customType, Animation animation) {
        this.gp = gp;

        this.worldX = worldX;
        this.worldY = worldY;

        this.animation = animation;

        this.rate = rate;
        this.speed = speed;
        this.gravity = gravity;
        this.angle = angle;
        this.lifetimeSeconds = lifetimeSeconds;
        this.coneSize = coneSize;
        this.variation = variation;

        this.customType = customType;

        this.burst = burst;
        this.collisionOn = collisionOn;

        emit();
    }

    public void emit() {
        if(burst) {
            if(rate < 1) {
                if(Math.random() < rate) {
                    spawnParticle();
                }
            } else {
                for (int i = 0; i < rate; i++) {
                    spawnParticle();
                }
            }
        }
    }

    void spawnParticle() {
        double ang = angle-coneSize/2+Math.random()*coneSize;
        double var = Math.random()*variation;

        double velx = (speed+var) * Math.cos(Math.toRadians(ang));
        double vely = (speed+var) * Math.sin(Math.toRadians(ang));

        gp.particles = Arrays.copyOf(gp.particles, gp.particles.length + 1);
        gp.particles[gp.particles.length-1] = new Particle(gp, animation, worldX, worldY,velx,vely,collisionOn,gravity,lifetimeSeconds, customType);

        gp.particles[gp.particles.length-1].worldX = worldX;
        gp.particles[gp.particles.length-1].worldY = worldY;
    }
}
