package com.example.theherooftheisland.entity;

import android.graphics.RectF;
import java.util.Random;
import com.example.theherooftheisland.main.GameView;

public class NPC_OldMan extends Entity {

    public NPC_OldMan(GameView gp) {
        super(gp);
        direction = "down";
        speed = 1;
        dialogueindex = 0;
        hieght = gp.tileSize;
        width = gp.tileSize;
        // AFTER
        float s = gp.speedScale;
        solidArea = new RectF();
        solidArea.left = 8 * s;
        solidArea.top = 16 * s;
        solidAreaDefaultX = (int) solidArea.left;
        solidAreaDefaultY = (int) solidArea.top;
        solidArea.right = solidArea.left + 32 * s;
        solidArea.bottom = solidArea.top + 32 * s;

        getOldManImage();
        setDialogue();
    }

    public void getOldManImage() {
        up1 = setup("npc/oldman_up_1", gp.tileSize, gp.tileSize);
        up2 = setup("npc/oldman_up_2", gp.tileSize, gp.tileSize);
        down1 = setup("npc/oldman_down_1", gp.tileSize, gp.tileSize);
        down2 = setup("npc/oldman_down_2", gp.tileSize, gp.tileSize);
        right1 = setup("npc/oldman_right_1", gp.tileSize, gp.tileSize);
        right2 = setup("npc/oldman_right_2", gp.tileSize, gp.tileSize);
        left1 = setup("npc/oldman_left_1", gp.tileSize, gp.tileSize);
        left2 = setup("npc/oldman_left_2", gp.tileSize, gp.tileSize);
    }

    public void setDialogue() {
        Dialogues[0] = "Hello traveler!";
        Dialogues[1] = "why are you here?";
        Dialogues[2] = "Do you think you can find  \n the secret chest???? \n aha hah hah ha";
        noMoreDialogue[0] = "Want to visit my shop?";
    }

    public void setAction() {
        actionLockCounter++;
        if (gp.EndingDialogue == true) {
            switch (direction) {
                case "nomove":
                    gp.EndingDialogue = false;
                    break;
                case "up":
                    direction = "down";
                    gp.EndingDialogue = false;
                    break;
                case "down":
                    direction = "up";
                    gp.EndingDialogue = false;
                    break;
                case "left":
                    direction = "right";
                    gp.EndingDialogue = false;
                    break;
                case "right":
                    direction = "left";
                    gp.EndingDialogue = false;
                    break;
            }
        } else {
            if (actionLockCounter == 120) {
                Random random = new Random();
                int i = random.nextInt(120) + 1;
                if (i <= 25) direction = "up";
                else if (i <= 50) direction = "down";
                else if (i <= 75) direction = "left";
                else if (i <= 100) direction = "right";
                else direction = "nomove";
                actionLockCounter = 0;
            }
        }
    }

    public void speak() {
        super.speak();
    }
}