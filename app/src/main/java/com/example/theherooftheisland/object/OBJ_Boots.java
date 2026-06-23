package com.example.theherooftheisland.object;

import com.example.theherooftheisland.main.GameView;
import com.example.theherooftheisland.entity.Entity;

public class OBJ_Boots extends Entity {

    public OBJ_Boots(GameView gp) {
        super(gp);
        name = "Boots";
        hieght = gp.tileSize;
        width = gp.tileSize;
        down1 = setup("objects/boots", gp.tileSize, gp.tileSize);
    }

}