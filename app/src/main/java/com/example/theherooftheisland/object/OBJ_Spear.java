package com.example.theherooftheisland.object;

import com.example.theherooftheisland.main.GameView;
import com.example.theherooftheisland.entity.Entity;

public class OBJ_Spear extends Entity {

    public OBJ_Spear(GameView gp) {
        super(gp);
        name = "spear";
        hieght = gp.tileSize * 2;
        width = gp.tileSize / 2;
        image1 = setup("red_guy/spear", width, hieght);
        image2 = setup("tools/Attack_spear_up", width * 2, hieght);
        image3 = setup("tools/Attack_spear_down", width * 2, hieght);
        image4 = setup("tools/Attack_spear_left", width * 4, hieght / 2);
        image5 = setup("tools/Attack_spear_right", width * 4, hieght / 2);
        image6 = setup("tools/Attack_spear_down1", width * 2, hieght);
        image7 = setup("tools/Attack_spear_down2", width * 2, hieght);
        image8 = setup("tools/Attack_spear_up1", width * 2, hieght);
        image9 = setup("tools/Attack_spear_up2", width * 2, hieght);
        image10 = setup("tools/spear_partical", width * 2, hieght);
        collision = false;
    }

}