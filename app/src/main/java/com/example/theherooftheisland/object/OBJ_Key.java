package com.example.theherooftheisland.object;

import com.example.theherooftheisland.main.GameView;
import com.example.theherooftheisland.entity.Entity;

public class OBJ_Key extends Entity {

    public OBJ_Key(GameView gp) {
        super(gp);
        name = "key";
        hieght = gp.tileSize;
        width = gp.tileSize;
        down1 = setup("objects/key", gp.tileSize, gp.tileSize);
    }

}