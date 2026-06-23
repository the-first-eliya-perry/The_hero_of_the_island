package com.example.theherooftheisland.main;

import android.graphics.RectF;

import com.example.theherooftheisland.entity.NPC_OldMan;

public class EventHandler {

    GameView gp;
    EventRect evnetRect[][];

    int previousEventX, previousEventY;
    boolean canTouchEvent = true;

    public EventHandler(GameView gp) {
        this.gp = gp;
        evnetRect = new EventRect[gp.maxWorldCol][gp.maxWorldRow];

        int col = 0;
        int row = 0;
        while (col < gp.maxWorldCol && row < gp.maxWorldRow) {
            evnetRect[col][row] = new EventRect();
            evnetRect[col][row].left = 23;
            evnetRect[col][row].top = 23;
            evnetRect[col][row].right = 23 + gp.tileSize / 4;
            evnetRect[col][row].bottom = 23 + gp.tileSize / 4;
            evnetRect[col][row].evnetRectDefaultX = (int) evnetRect[col][row].left;
            evnetRect[col][row].evnetRectDefaultY = (int) evnetRect[col][row].top;
            col++;
            if (col == gp.maxWorldCol) {
                col = 0;
                row++;
            }
        }
    }

    public void checkEvent() {
        int xDistanse = (int) Math.abs(gp.player.worldX - previousEventX);
        int yDistanse = (int) Math.abs(gp.player.worldY - previousEventY);
        int distanse = Math.max(xDistanse, yDistanse);
        if (distanse > gp.tileSize) {
            canTouchEvent = true;
        }

        if (canTouchEvent == true) {
            if (gp.GameState == gp.PlayState) {
                if (hit(24, 16, "any")) damagePit(24, 16, gp.DialogueState);
                if (hit(27, 16, "right")) teleport(27, 16, gp.DialogueState, 37, 10);
                if (hit(42, 21, "any")) teleport(39, 21, gp.DialogueState, 25, 25);
                if (hit(23, 12, "up")) healingPool(23, 12, gp.DialogueState);
                if (hit(22, 12, "up")) healingPool(22, 12, gp.DialogueState);
                if (hit(24, 12, "up")) healingPool(24, 12, gp.DialogueState);
            }
            else if (gp.GameState == gp.HutState) {
                if (hit(6, 10, "down")) getting_out_hut(gp.WaitState);
                if (hit(1, 1, "any")) touchBed();
            }
            else if(gp.GameState == gp.WaitState){
                if (hit(25, 22, "right")) healingPool(27, 22, gp.DialogueState);
                if (hit(26, 23, "up")) healingPool(27, 22, gp.DialogueState);
                if (hit(20, 24, "left")) starting_rade();
                if (hit(28, 24, "right")) starting_rade();
                if (hit(24, 20, "up")) starting_rade();
                if (hit(24, 28, "down")) starting_rade();
                if (hit(22, 23, "up")) getting_into_hut(gp.HutState);
            }
        }
    }

    private void touchBed() {
        gp.GameState = gp.ConfirmState;
        gp.ui.confirmMessage = "Leave to main menu?";
        canTouchEvent = false;
    }
    private void starting_rade() {
        gp.GameState = gp.PlayState;
        gp.tileM.loadMap("maps/ranked_rade.txt");
        gp.rades.in_wait = false;
        gp.rades.startRade(gp.rades.radeNum);
    }

    public boolean hit(int col, int row, String reqDirection) {
        boolean hit = false;

        // Use temporary rects instead of modifying solidArea
        RectF playerRect = new RectF(
                (float)(gp.player.worldX + gp.player.solidArea.left),
                (float)(gp.player.worldY + gp.player.solidArea.top),
                (float)(gp.player.worldX + gp.player.solidArea.right),
                (float)(gp.player.worldY + gp.player.solidArea.bottom)
        );

        RectF eventRect = new RectF(
                col * gp.tileSize + evnetRect[col][row].evnetRectDefaultX,
                row * gp.tileSize + evnetRect[col][row].evnetRectDefaultY,
                col * gp.tileSize + evnetRect[col][row].evnetRectDefaultX + gp.tileSize / 4f,
                row * gp.tileSize + evnetRect[col][row].evnetRectDefaultY + gp.tileSize / 4f
        );

        if (RectF.intersects(playerRect, eventRect)
                && evnetRect[col][row].EventDone == false) {
            if (reqDirection.contentEquals("any") ||
                    gp.player.direction.contentEquals(reqDirection)) {
                hit = true;
                previousEventX = (int) gp.player.worldX;
                previousEventY = (int) gp.player.worldY;
            }
        }

        return hit;
    }

    private void damagePit(int col, int row, int GameState) {
        gp.GameState = GameState;
        gp.player.Event = true;
        gp.ui.currentDialogue = "you fall into a pit!";
        gp.player.life -= 1;
        canTouchEvent = false;
    }

    public void healingPool(int col, int row, int GameState) {
        if (gp.player.life < gp.player.maxLife) {
            gp.GameState = GameState;
            gp.player.Event = true;
            gp.ui.currentDialogue = "your healing";
            gp.player.life++;
        }
    }

    private void teleport(int col, int row, int GameState, int x, int y) {
        gp.GameState = GameState;
        gp.player.Event = true;
        gp.ui.currentDialogue = "you teleported yourself!";
        gp.player.worldX = gp.tileSize * x;
        gp.player.worldY = gp.tileSize * y;
        gp.unSeen.worldX = gp.tileSize * x;
        gp.unSeen.worldY = gp.tileSize * y;
        gp.player.life -= 1;
        canTouchEvent = false;
    }

    private void getting_into_hut(int GameState) {
        gp.GameState = 6;
        gp.maxWorldCol = 11;
        gp.maxWorldRow = 10;
        gp.tileM.mapTileNum = new int[gp.maxWorldCol][gp.maxWorldRow];
        gp.tileM.loadMap("maps/hut.txt");

        // Clear NPCs and monsters
        for (int i = 0; i < gp.npc.length; i++) gp.npc[i] = null;
        for (int i = 0; i < gp.monster.length; i++) gp.monster[i] = null;

        // Reset player position
        gp.player.worldX = gp.tileSize * 5;
        gp.player.worldY = gp.tileSize * 5;
        gp.unSeen.worldX = gp.tileSize * 5;
        gp.unSeen.worldY = gp.tileSize * 5;

        //create npc
        gp.npc[0] = new NPC_OldMan(gp);
        gp.npc[0].worldX = gp.tileSize * 6;
        gp.npc[0].worldY = gp.tileSize * 2;

        // Reset joystick state!
        gp.isMoving = false;
        gp.moveAngle = 0f;
        gp.isAttacking = false;
        gp.joystickActive = false;
        gp.joystickPointerID = -1;
        gp.keyH.upPressed = false;
        gp.keyH.downPressed = false;
         gp.keyH.leftPressed = false;
        gp.keyH.rightPressed = false;

        canTouchEvent = false;
    }

    private void getting_out_hut(int GameState) {
        gp.GameState = GameState;
        gp.maxWorldCol = 50;
        gp.maxWorldRow = 50;
        gp.tileM.mapTileNum = new int[gp.maxWorldCol][gp.maxWorldRow];
        gp.tileM.loadMap("maps/ranks.txt");
        // Restore NPCs and monsters
        // !            gp.aSetter.setNPC();
        //            gp.aSetter.setMonster();
        // Reset player position
        gp.player.worldX = gp.tileSize * 22;
        gp.player.worldY = gp.tileSize * 23;
        gp.unSeen.worldX = gp.tileSize * 22;
        gp.unSeen.worldY = gp.tileSize * 23;

        //deleat npc
        gp.npc[0] = null;

        // Reset joystick state
        gp.isMoving = false;
        gp.moveAngle = 0f;
        gp.isAttacking = false;
        gp.joystickActive = false;
        gp.joystickPointerID = -1;
        gp.keyH.upPressed = false;
        gp.keyH.downPressed = false;
        gp.keyH.leftPressed = false;
        gp.keyH.rightPressed = false;

        canTouchEvent = false;
    }
}