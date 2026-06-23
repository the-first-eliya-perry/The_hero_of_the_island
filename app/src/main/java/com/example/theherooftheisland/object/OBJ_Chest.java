package com.example.theherooftheisland.object;

import com.example.theherooftheisland.main.GameView;
import com.example.theherooftheisland.entity.Entity;

public class OBJ_Chest extends Entity {

    public OBJ_Chest(GameView gp) {
        super(gp);
        name = "Chest";
        hieght = gp.tileSize;
        width = gp.tileSize;
        down1 = setup("objects/chest", gp.tileSize, gp.tileSize);
        collision = true;
    }

}