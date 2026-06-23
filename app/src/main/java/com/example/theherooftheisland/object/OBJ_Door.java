package com.example.theherooftheisland.object;

import com.example.theherooftheisland.main.GameView;
import com.example.theherooftheisland.entity.Entity;

public class OBJ_Door extends Entity {

    public OBJ_Door(GameView gp) {
        super(gp);
        name = "Door";
        hieght = gp.tileSize;
        width = gp.tileSize;
        down1 = setup("objects/door", gp.tileSize, gp.tileSize);
        collision = true;
        float s = gp.speedScale;
        solidArea.left = 0;
        solidArea.top = 16 * s;
        solidArea.right = 48 * s;
        solidArea.bottom = 48 * s;
        solidAreaDefaultX = (int) solidArea.left;
        solidAreaDefaultY = (int) solidArea.top;
    }

}