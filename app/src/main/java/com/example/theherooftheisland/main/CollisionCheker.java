package com.example.theherooftheisland.main;

import android.graphics.RectF;
import com.example.theherooftheisland.entity.Entity;

public class CollisionCheker {

    GameView gp;

    public CollisionCheker(GameView gp) {
        this.gp = gp;
    }

    public void checkTile(Entity entity) {
        double entityLeftWorldX = entity.worldX + entity.solidArea.left;
        double entityRightWorldX = entity.worldX + entity.solidArea.right;
        double entityTopWorldY = entity.worldY + entity.solidArea.top;
        double entityBottomWorldY = entity.worldY + entity.solidArea.bottom;

        int entityLeftCol = (int)(entityLeftWorldX / gp.tileSize);
        int entityRightCol = (int)(entityRightWorldX / gp.tileSize);
        int entityTopRow = (int)(entityTopWorldY / gp.tileSize);
        int entityBottomRow = (int)(entityBottomWorldY / gp.tileSize);

        // Clamp to map bounds
        entityLeftCol = Math.max(0, Math.min(entityLeftCol, gp.maxWorldCol - 1));
        entityRightCol = Math.max(0, Math.min(entityRightCol, gp.maxWorldCol - 1));
        entityTopRow = Math.max(0, Math.min(entityTopRow, gp.maxWorldRow - 1));
        entityBottomRow = Math.max(0, Math.min(entityBottomRow, gp.maxWorldRow - 1));

        int tileNum1, tileNum2;

        switch (entity.direction) {
            case "up":
                entityTopRow = (int)((entityTopWorldY - entity.speed) / gp.tileSize);
                entityTopRow = Math.max(0, Math.min(entityTopRow, gp.maxWorldRow - 1));
                entityLeftCol = Math.max(0, Math.min(entityLeftCol, gp.maxWorldCol - 1));
                entityRightCol = Math.max(0, Math.min(entityRightCol, gp.maxWorldCol - 1));
                tileNum1 = gp.tileM.mapTileNum[entityLeftCol][entityTopRow];
                tileNum2 = gp.tileM.mapTileNum[entityRightCol][entityTopRow];
                if (gp.tileM.tile[tileNum1] != null && gp.tileM.tile[tileNum2] != null)
                    if (gp.tileM.tile[tileNum1].collision || gp.tileM.tile[tileNum2].collision)
                        entity.collisionOn = true;
                break;
            case "down":
                entityBottomRow = (int)((entityBottomWorldY + entity.speed) / gp.tileSize);
                entityBottomRow = Math.max(0, Math.min(entityBottomRow, gp.maxWorldRow - 1));
                entityLeftCol = Math.max(0, Math.min(entityLeftCol, gp.maxWorldCol - 1));
                entityRightCol = Math.max(0, Math.min(entityRightCol, gp.maxWorldCol - 1));
                tileNum1 = gp.tileM.mapTileNum[entityLeftCol][entityBottomRow];
                tileNum2 = gp.tileM.mapTileNum[entityRightCol][entityBottomRow];
                if (gp.tileM.tile[tileNum1] != null && gp.tileM.tile[tileNum2] != null)
                    if (gp.tileM.tile[tileNum1].collision || gp.tileM.tile[tileNum2].collision)
                        entity.collisionOn = true;
                break;
            case "left":
                entityLeftCol = (int)((entityLeftWorldX - entity.speed) / gp.tileSize);
                entityLeftCol = Math.max(0, Math.min(entityLeftCol, gp.maxWorldCol - 1));
                entityTopRow = Math.max(0, Math.min(entityTopRow, gp.maxWorldRow - 1));
                entityBottomRow = Math.max(0, Math.min(entityBottomRow, gp.maxWorldRow - 1));
                tileNum1 = gp.tileM.mapTileNum[entityLeftCol][entityTopRow];
                tileNum2 = gp.tileM.mapTileNum[entityLeftCol][entityBottomRow];
                if (gp.tileM.tile[tileNum1] != null && gp.tileM.tile[tileNum2] != null)
                    if (gp.tileM.tile[tileNum1].collision || gp.tileM.tile[tileNum2].collision)
                        entity.collisionOn = true;
                break;
            case "right":
                entityRightCol = (int)((entityRightWorldX + entity.speed) / gp.tileSize);
                entityRightCol = Math.max(0, Math.min(entityRightCol, gp.maxWorldCol - 1));
                entityTopRow = Math.max(0, Math.min(entityTopRow, gp.maxWorldRow - 1));
                entityBottomRow = Math.max(0, Math.min(entityBottomRow, gp.maxWorldRow - 1));
                tileNum1 = gp.tileM.mapTileNum[entityRightCol][entityTopRow];
                tileNum2 = gp.tileM.mapTileNum[entityRightCol][entityBottomRow];
                if (gp.tileM.tile[tileNum1] != null && gp.tileM.tile[tileNum2] != null)
                    if (gp.tileM.tile[tileNum1].collision || gp.tileM.tile[tileNum2].collision)
                        entity.collisionOn = true;
                break;
        }
    }

    public int checkObject(Entity entity, boolean player) {
        int index = 999;
        for (int i = 0; i < gp.obj.length; i++) {
            if (gp.obj[i] != null) {
                // Create temporary rects with world position
                RectF entityRect = new RectF(
                        (float)(entity.worldX + entity.solidArea.left),
                        (float)(entity.worldY + entity.solidArea.top),
                        (float)(entity.worldX + entity.solidArea.right),
                        (float)(entity.worldY + entity.solidArea.bottom)
                );
                RectF objRect = new RectF(
                        (float)(gp.obj[i].worldX + gp.obj[i].solidArea.left),
                        (float)(gp.obj[i].worldY + gp.obj[i].solidArea.top),
                        (float)(gp.obj[i].worldX + gp.obj[i].solidArea.right),
                        (float)(gp.obj[i].worldY + gp.obj[i].solidArea.bottom)
                );

                // Offset by direction
                switch (entity.direction) {
                    case "up": entityRect.top -= entity.speed; break;
                    case "down": entityRect.bottom += entity.speed; break;
                    case "left": entityRect.left -= entity.speed; break;
                    case "right": entityRect.right += entity.speed; break;
                }

                if (RectF.intersects(entityRect, objRect)) {
                    if (gp.obj[i].collision) entity.collisionOn = true;
                    if (player) index = i;
                }
            }
        }
        return index;
    }

    public boolean checkTileswim(Entity entity, boolean canSwim) {
        double entityLeftWorldX = entity.worldX + entity.solidArea.left;
        double entityRightWorldX = entity.worldX + entity.solidArea.right;
        double entityTopWorldY = entity.worldY + entity.solidArea.top;
        double entityBottomWorldY = entity.worldY + entity.solidArea.bottom;

        int entityLeftCol = (int)(entityLeftWorldX / gp.tileSize);
        int entityRightCol = (int)(entityRightWorldX / gp.tileSize);
        int entityTopRow = (int)(entityTopWorldY / gp.tileSize);
        int entityBottomRow = (int)(entityBottomWorldY / gp.tileSize);

        // Clamp all to map bounds first
        entityLeftCol = Math.max(0, Math.min(entityLeftCol, gp.maxWorldCol - 1));
        entityRightCol = Math.max(0, Math.min(entityRightCol, gp.maxWorldCol - 1));
        entityTopRow = Math.max(0, Math.min(entityTopRow, gp.maxWorldRow - 1));
        entityBottomRow = Math.max(0, Math.min(entityBottomRow, gp.maxWorldRow - 1));

        int tileNum1, tileNum2;

        switch (entity.direction) {
            case "up":
                entityTopRow = Math.max(0, Math.min(
                        (int)((entityTopWorldY - entity.speed) / gp.tileSize), gp.maxWorldRow - 1));
                entityLeftCol = Math.max(0, Math.min(entityLeftCol, gp.maxWorldCol - 1));
                entityRightCol = Math.max(0, Math.min(entityRightCol, gp.maxWorldCol - 1));
                entityBottomRow = Math.max(0, Math.min(entityBottomRow, gp.maxWorldRow - 1));
                tileNum1 = gp.tileM.mapTileNum[entityLeftCol][entityBottomRow];
                tileNum2 = gp.tileM.mapTileNum[entityRightCol][entityBottomRow];
                if (gp.tileM.tile[tileNum1] != null && gp.tileM.tile[tileNum2] != null) {
                    if (gp.tileM.tile[tileNum1].swim || gp.tileM.tile[tileNum2].swim) {
                        if (canSwim) entity.swimOn = true;
                        else entity.collisionOn = true;
                    }
                }
                break;
            case "down":
                entityBottomRow = Math.max(0, Math.min(
                        (int)((entityBottomWorldY + entity.speed) / gp.tileSize), gp.maxWorldRow - 1));
                entityLeftCol = Math.max(0, Math.min(entityLeftCol, gp.maxWorldCol - 1));
                entityRightCol = Math.max(0, Math.min(entityRightCol, gp.maxWorldCol - 1));
                tileNum1 = gp.tileM.mapTileNum[entityLeftCol][entityBottomRow];
                tileNum2 = gp.tileM.mapTileNum[entityRightCol][entityBottomRow];
                if (gp.tileM.tile[tileNum1] != null && gp.tileM.tile[tileNum2] != null) {
                    if (gp.tileM.tile[tileNum1].swim || gp.tileM.tile[tileNum2].swim) {
                        if (canSwim) entity.swimOn = true;
                        else entity.collisionOn = true;
                    }
                }
                break;
            case "left":
                entityLeftCol = Math.max(0, Math.min(
                        (int)((entityLeftWorldX - entity.speed) / gp.tileSize), gp.maxWorldCol - 1));
                entityTopRow = Math.max(0, Math.min(entityTopRow, gp.maxWorldRow - 1));
                entityBottomRow = Math.max(0, Math.min(entityBottomRow, gp.maxWorldRow - 1));
                tileNum1 = gp.tileM.mapTileNum[entityLeftCol][entityTopRow];
                tileNum2 = gp.tileM.mapTileNum[entityLeftCol][entityBottomRow];
                if (gp.tileM.tile[tileNum1] != null && gp.tileM.tile[tileNum2] != null) {
                    if (gp.tileM.tile[tileNum1].swim || gp.tileM.tile[tileNum2].swim) {
                        if (canSwim) entity.swimOn = true;
                        else entity.collisionOn = true;
                    }
                }
                break;
            case "right":
                entityRightCol = Math.max(0, Math.min(
                        (int)((entityRightWorldX + entity.speed) / gp.tileSize), gp.maxWorldCol - 1));
                entityTopRow = Math.max(0, Math.min(entityTopRow, gp.maxWorldRow - 1));
                entityBottomRow = Math.max(0, Math.min(entityBottomRow, gp.maxWorldRow - 1));
                tileNum1 = gp.tileM.mapTileNum[entityRightCol][entityTopRow];
                tileNum2 = gp.tileM.mapTileNum[entityRightCol][entityBottomRow];
                if (gp.tileM.tile[tileNum1] != null && gp.tileM.tile[tileNum2] != null) {
                    if (gp.tileM.tile[tileNum1].swim || gp.tileM.tile[tileNum2].swim) {
                        if (canSwim) entity.swimOn = true;
                        else entity.collisionOn = true;
                    }
                }
                break;
        }
        return entity.swimOn;
    }

    public int checkEntity(Entity entity, Entity[] target) {
        int index = 999;
        for (int i = 0; i < target.length; i++) {
            if (target[i] != null && target[i] != entity) {
                RectF entityRect = new RectF(
                        (float)(entity.worldX + entity.solidArea.left),
                        (float)(entity.worldY + entity.solidArea.top),
                        (float)(entity.worldX + entity.solidArea.right),
                        (float)(entity.worldY + entity.solidArea.bottom)
                );
                RectF targetRect = new RectF(
                        (float)(target[i].worldX + target[i].solidArea.left),
                        (float)(target[i].worldY + target[i].solidArea.top),
                        (float)(target[i].worldX + target[i].solidArea.right),
                        (float)(target[i].worldY + target[i].solidArea.bottom)
                );

                switch (entity.direction) {
                    case "up": entityRect.top -= entity.speed; break;
                    case "down": entityRect.bottom += entity.speed; break;
                    case "left": entityRect.left -= entity.speed; break;
                    case "right": entityRect.right += entity.speed; break;
                }

                if (RectF.intersects(entityRect, targetRect)) {
                    entity.collisionOn = true;
                    index = i;
                }
            }
        }
        return index;
    }

    public boolean checkPlayer(Entity entity) {
        boolean contactPlayer = false;

        RectF entityRect = new RectF(
                (float)(entity.worldX + entity.solidArea.left),
                (float)(entity.worldY + entity.solidArea.top),
                (float)(entity.worldX + entity.solidArea.right),
                (float)(entity.worldY + entity.solidArea.bottom)
        );
        RectF playerRect = new RectF(
                (float)(gp.player.worldX + gp.player.solidArea.left),
                (float)(gp.player.worldY + gp.player.solidArea.top),
                (float)(gp.player.worldX + gp.player.solidArea.right),
                (float)(gp.player.worldY + gp.player.solidArea.bottom)
        );

        switch (entity.direction) {
            case "up": entityRect.top -= entity.speed; break;
            case "down": entityRect.bottom += entity.speed; break;
            case "left": entityRect.left -= entity.speed; break;
            case "right": entityRect.right += entity.speed; break;
        }

        if (RectF.intersects(entityRect, playerRect)) {
            entity.collisionOn = true;
            contactPlayer = true;
        }

        return contactPlayer;
    }
}