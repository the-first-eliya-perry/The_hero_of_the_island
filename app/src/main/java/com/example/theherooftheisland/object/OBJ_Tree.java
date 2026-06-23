package com.example.theherooftheisland.object;

import com.example.theherooftheisland.main.GameView;
import com.example.theherooftheisland.entity.Entity;

public class OBJ_Tree extends Entity {

    public OBJ_Tree(GameView gp) {
        super(gp);
        name = "tree";
        hieght = gp.tileSize * 4;
        width = gp.tileSize * 3;
        down1 = setup("objects/big_tree", gp.tileSize * 6, gp.tileSize * 4);
        collision = true;
        float s = gp.speedScale;
        solidArea.left = 0;
        solidArea.top = 16 * s;
        solidArea.right = 32 * s;
        solidArea.bottom = 64 * s;
        solidAreaDefaultX = (int) solidArea.left;
        solidAreaDefaultY = (int) solidArea.top;
    }

}