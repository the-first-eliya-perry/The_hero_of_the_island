package com.example.theherooftheisland.monster;

import java.util.Random;
import com.example.theherooftheisland.entity.Entity;
import com.example.theherooftheisland.main.GameView;

public class MON_GreenSlime extends Entity {

    GameView gp;
    public MON_GreenSlime(GameView gp) {
        super(gp);
        this.gp = gp;
        Etype = "monster";
        type = 2;
        name = "Green Slime";
        speed = 2 * gp.speedScale;
        diagnalspeed = 1.7 * gp.speedScale;
        maxLife = 4;
        life = maxLife;
        exp = 2;
        coin = 1;
        hieght = gp.tileSize;
        width = gp.tileSize;
        // AFTER
        float s = gp.speedScale;
        solidArea.left = 3 * s;
        solidArea.top = 18 * s;
        solidArea.right = solidArea.left + 42 * s;
        solidArea.bottom = solidArea.top + 30 * s;
        solidAreaDefaultX = (int) solidArea.left;
        solidAreaDefaultY = (int) solidArea.top;
        lastDirectionX = "down";
        direction = "down";
        getImage();
    }

    public void getImage() {
        up1 = setup("monster/greenslime_up_1", gp.tileSize, gp.tileSize);
        up2 = setup("monster/greenslime_up_2", gp.tileSize, gp.tileSize);
        down1 = setup("monster/greenslime_down_1", gp.tileSize, gp.tileSize);
        down2 = setup("monster/greenslime_down_2", gp.tileSize, gp.tileSize);
        left1 = setup("monster/greenslime_down_left_1", gp.tileSize, gp.tileSize);
        left2 = setup("monster/greenslime_down_left_2", gp.tileSize, gp.tileSize);
        right1 = setup("monster/greenslime_down_right_1", gp.tileSize, gp.tileSize);
        right2 = setup("monster/greenslime_down_right_2", gp.tileSize, gp.tileSize);
    }

    public void setAction() {
        actionLockCounter++;
        double deltaX = worldX - gp.player.worldX;
        double deltaY = worldY - gp.player.worldY;
        double distanceFrom = Math.sqrt(deltaX * deltaX + deltaY * deltaY);
        distance = distanceFrom;

        if (distance <= gp.tileSize * 5 * gp.speedScale) {
            // Chase player
            if (Math.abs(deltaX) > Math.abs(deltaY)) {
                // Move horizontally
                if (deltaX > 0) {
                    direction = "left";
                    lastDirectionX = "left";
                } else {
                    direction = "right";
                    lastDirectionX = "right";
                }
            } else {
                // Move vertically
                if (deltaY > 0) {
                    direction = "up";
                    lastDirectionY = "up";
                } else {
                    direction = "down";
                    lastDirectionY = "down";
                }
            }
            actionLockCounter = 0;
        } else if (actionLockCounter >= 120) {
            Random random = new Random();
            int i = random.nextInt(120) + 1;
            if (i <= 25) { direction = "up"; lastDirectionY = "up"; }
            else if (i <= 50) { direction = "down"; lastDirectionY = "down"; }
            else if (i <= 75) { direction = "left"; lastDirectionX = "left"; }
            else if (i <= 100) { direction = "right"; lastDirectionX = "right"; }
            else { direction = "nomove"; }
            actionLockCounter = 0;
        }
    }
}