package com.example.theherooftheisland.entity;

import android.app.GameState;

import com.example.theherooftheisland.main.GameView;
import com.example.theherooftheisland.main.KeyHandler;

public class UnSee extends Entity {

    KeyHandler keyH;
    public final int screenX;
    public final int screenY;

    public UnSee(GameView gp, KeyHandler keyH) {
        super(gp);
        this.keyH = keyH;

        screenX = gp.screenWidth / 2;
        screenY = gp.screenHeight / 2;

        setDefaultValus();
    }

    public void setDefaultValus() {
     //   worldX = gp.tileSize * 25 - (gp.tileSize / 2);
     //   worldY = gp.tileSize * 25 - (gp.tileSize / 2);
        worldX = gp.player.worldX;
        worldY = gp.player.worldY;
        speed = 4 * gp.speedScale;
        diagnalspeed = 2.82842712475 * gp.speedScale;
        direction = "down";
        lastDirectionX = "right";
        lastDirectionY = direction;
    }

    public void update() {
        if(gp.GameState == gp.PlayState || gp.GameState == gp.WaitState){
            boolean contactPlayer = gp.player.place();

            if (gp.isMoving && contactPlayer) {
                double moveSpeed = gp.keyH.CtrlPressed && gp.player.stumina > 0 ? speed + 2 : speed;
                worldX += Math.cos(gp.moveAngle) * moveSpeed;
                worldY += Math.sin(gp.moveAngle) * moveSpeed;
            }
        }
        else if (gp.GameState == gp.HutState){
            worldX = gp.tileSize * 5 - (gp.tileSize / 2);
            worldY = gp.tileSize * 6 - (gp.tileSize / 2);
        }

    }
}