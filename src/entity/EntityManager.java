package entity;

import entity.enemy.Bat;
import entity.enemy.Slug;
import main.GamePanel;
import particle.ParticleEmitter;

import java.awt.image.BufferedImage;
import java.util.Arrays;

public class EntityManager {
    GamePanel gp;

    public EntityManager(GamePanel gp) {
        this.gp = gp;
    }

    public void spawnEnemies() {
        summonEnemy(new Bat(gp), 1500, 200);
//        summonEnemy(new Slug(gp), 1400, 200);
    }

    public void summonEnemy(Entity entity, int x, int y) {
        gp.enemies = Arrays.copyOf(gp.enemies, gp.enemies.length + 1);
        gp.enemies[gp.enemies.length-1] = entity;
        gp.enemies[gp.enemies.length-1].worldX = x;
        gp.enemies[gp.enemies.length-1].worldY = y;
    }
}
