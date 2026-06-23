package com.example.theherooftheisland.object;

import com.example.theherooftheisland.main.GameView;
import com.example.theherooftheisland.entity.Entity;

public class OBJ_Shield extends Entity {

    public OBJ_Shield(GameView gp) {
        super(gp);
        name = "Shield";
        hieght = gp.tileSize + gp.tileSize / 2;
        width = gp.tileSize / 2;
        down1 = setup("tools/shield_wood", gp.tileSize, gp.tileSize);
        collision = false;
        defenseValue = 1;
    }

}