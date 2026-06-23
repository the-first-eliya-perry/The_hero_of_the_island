package com.example.theherooftheisland.object;

import com.example.theherooftheisland.main.GameView;
import com.example.theherooftheisland.entity.Entity;

public class OBJ_Heart extends Entity {

    public OBJ_Heart(GameView gp) {
        super(gp);
        name = "Heart";
        hieght = gp.tileSize;
        width = gp.tileSize;
        image1 = setup("objects/heart_full", gp.tileSize, gp.tileSize);
        image2 = setup("objects/heart_half", gp.tileSize, gp.tileSize);
        image3 = setup("objects/heart_blank", gp.tileSize, gp.tileSize);
        collision = true;
    }

}