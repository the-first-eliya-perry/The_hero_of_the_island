package com.example.theherooftheisland.object;

import com.example.theherooftheisland.main.GameView;
import com.example.theherooftheisland.entity.Entity;

public class OBJ_Sword extends Entity {

    public OBJ_Sword(GameView gp) {
        super(gp);
        name = "Sword";
        hieght = gp.tileSize + gp.tileSize / 2;
        width = gp.tileSize / 2;
        image1 = setup("tools/sword(1)", width, hieght);
        down1 = setup("tools/sword_normal", gp.tileSize, gp.tileSize);
        collision = true;
        attackValue = 1;
    }

}