package entity;

import entity.enemy.Bat;
import main.GamePanel;
import particle.Particle;

import java.awt.*;
import java.util.Objects;

public class CollisionChecker {
    GamePanel gp;

    public CollisionChecker(GamePanel gp) {
        this.gp = gp;
    }

    public void checkCollision(Entity entity) {
        double entityLeftWorldX = entity.worldX + entity.solidArea.x - (double)entity.solidArea.width/2;
        double entityRightWorldX = entity.worldX - entity.solidArea.x + (double)entity.solidArea.width/2;
        double entityTopWorldY = entity.worldY + entity.solidArea.y - (double)entity.solidArea.height/2;
        double entityBottomWorldY = entity.worldY - entity.solidArea.y + (double)entity.solidArea.height/2;

        int entityLeftCol = (int) (entityLeftWorldX/gp.tileSize);
        int entityRightCol = (int) (entityRightWorldX/gp.tileSize);

        int entityTopRow = (int) (entityTopWorldY/gp.tileSize);
        int entityBottomRow = (int) (entityBottomWorldY/gp.tileSize);

        int tileNum1, tileNum2;

        if(entity.velocityY > 0) {
            int bottomRow = (int) (entityBottomWorldY + entity.velocityY) / gp.tileSize;
            tileNum1 = gp.tileM.mapTileNum[bottomRow][entityRightCol];
            tileNum2 = gp.tileM.mapTileNum[bottomRow][entityLeftCol];
            if (gp.tileM.tile[tileNum1].collision || gp.tileM.tile[tileNum2].collision) {
                entity.touchingGround = true;
            }
        }
        if(entity.velocityY < 0) {
            int topRow = (int) (entityTopWorldY + entity.velocityY) / gp.tileSize;
            tileNum1 = gp.tileM.mapTileNum[topRow][entityRightCol];
            tileNum2 = gp.tileM.mapTileNum[topRow][entityLeftCol];
            if (gp.tileM.tile[tileNum1].collision || gp.tileM.tile[tileNum2].collision) {
                entity.touchingCeil = true;
            }
        }
        if(entity.velocityX > 0) {
            int rightCol = (int) (entityRightWorldX + entity.velocityX) / gp.tileSize;
            tileNum1 = gp.tileM.mapTileNum[entityTopRow][rightCol];
            tileNum2 = gp.tileM.mapTileNum[entityBottomRow][rightCol];
            if (gp.tileM.tile[tileNum1].collision || gp.tileM.tile[tileNum2].collision) {
                entity.collisionOn = true;
            }
        }
        if(entity.velocityX < 0) {
            int leftCol = (int) (entityLeftWorldX + entity.velocityX) / gp.tileSize;
            tileNum1 = gp.tileM.mapTileNum[entityTopRow][leftCol];
            tileNum2 = gp.tileM.mapTileNum[entityBottomRow][leftCol];
            if (gp.tileM.tile[tileNum1].collision || gp.tileM.tile[tileNum2].collision) {
                entity.collisionOn = true;
            }
        }
    }

    public void checkAttackEntity(Entity source, int attackIndex, Entity target) {
        int eX = target.solidArea.x;
        int eY = target.solidArea.y;

        target.solidArea.x = target.worldX-target.solidArea.width/2;
        target.solidArea.y = target.worldY-target.solidArea.height/2;

        Rectangle attackArea = source.attackAreas[attackIndex];
        attackArea.x = source.worldX;
        attackArea.y = source.worldY-attackArea.height/2;
        if(Objects.equals(source.direction, "left")) {
            attackArea.x -= attackArea.width;
        }
        if(attackArea.intersects(target.solidArea)) {
            target.hurt(source);
        }

        target.solidArea.x = eX;
        target.solidArea.y = eY;
    }

    public void checkProjectileAttackEntity(Entity source, Entity target) {
        int eX = target.solidArea.x;
        int eY = target.solidArea.y;

        target.solidArea.x = target.worldX-target.solidArea.width/2;
        target.solidArea.y = target.worldY-target.solidArea.height/2;

        Rectangle attackArea = source.solidArea.getBounds();
        attackArea.x = source.worldX+source.solidArea.width/2;
        attackArea.y = source.worldY+source.solidArea.width/2;

        if(attackArea.intersects(target.solidArea)  && target.iFrames <= 0) {
            target.hurt(source);
            source.collisionOn = true;
        }

        target.solidArea.x = eX;
        target.solidArea.y = eY;
    }
}
