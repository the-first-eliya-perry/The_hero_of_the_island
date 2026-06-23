package com.example.theherooftheisland.entity;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import com.example.theherooftheisland.main.GameView;
import com.example.theherooftheisland.main.UtilityTool;

public class Entity {

    public GameView gp;

    // IMAGES
    public Bitmap up1, up2, down1, down2, left1, left2, right1, right2, nomove;
    public Bitmap swimup1, swimup2, swimdown1, swimdown2, swimnomove, swimleft1, swimleft2, swimright1, swimright2;
    public Bitmap attackUp1, attackUp2, attackDown1, attackDown2, attackLeft1, attackLeft2, attackRight1, attackRight2, tree;
    public Bitmap head_down_left, head_strate, head_down_right, head_up1, head_up2, head_up_right, head_up_left, head_left, head_right,
            head_down, head_s_up, head_s_up_right, head_s_up_left, head_s_strate, head_s_down_right, head_s_down_left, head_s_left, head_s_right;
    public Bitmap image1, image2, image3, image4, image5, image6, image7, image8, image9, image10;
    public Bitmap up_right_1, up_right_2, up_left_1, up_left_2, left_1, left_2, right_1, right_2;
    public Bitmap head_up_right_1, head_up_right_2, head_up_left_1, head_up_left_2, head_right_1, head_right_2, head_left_1, head_left_2;
    public Bitmap sword;

    // SOLID AREA
    public RectF solidArea = new RectF(0, 0, 48, 48);
    public RectF attackArea = new RectF(0, 0, 0, 0);
    public RectF cameraArea = new RectF(0, 0, 0, 0);
    public int solidAreaDefaultX, solidAreaDefaultY;
    public int cameraAreaDefaultX, cameraAreaDefaultY;
    public boolean collision = false;

    // DIALOGUE
    public String Dialogues[] = new String[20];
    public String noMoreDialogue[] = new String[1];

    // STATE
    public double worldX, worldY;
    public String direction = "down";
    public int spriteNum = 1;
    public int dialogueindex = 0;
    public boolean collisionOn = false;
    public boolean invincible = false;
    public boolean pereper_attacking = false;
    public boolean attacking = false;

    // COUNTERS
    public int spriteCounter = 0;
    public int actionLockCounter = 0;
    public int invincibleCounter = 0;

    // CHARACTER ATTRIBUTES
    public String lastDirection;
    public String lastDirectionY;
    public String lastDirectionX;
    public int hieght, width;
    public int type;
    public String name;
    public boolean swimOn = false;
    public static int swimLevel;
    public boolean NPCcanSwim = false;
    public double speed;
    public double diagnalspeed;
    public int BoostTime;
    public int maxLife;
    public int life;
    public int level;
    public int strength;
    public int dexterity;
    public int attack;
    public int defense;
    public int exp;
    public int nextLevelExp;
    public int coin;
    public Entity currentWeapon;
    public Entity currentShield;

    // ITEM ATTRIBUTES
    public int attackValue;
    public int defenseValue;

    // KNOCKBACK
    public boolean knockback = false;
    public int knockbackCounter = 0;
    public double knockbackX = 0;
    public double knockbackY = 0;

    // OTHER
    public int stumina;
    public double playerX, playerY;
    public double distance;
    public String Etype;

    public Entity(GameView gp) {
        this.gp = gp;
    }

    public void setAction() {}

    public void speak() {
        switch (gp.player.direction) {
            case "up": direction = "down"; break;
            case "down": direction = "up"; break;
            case "left": direction = "right"; break;
            case "right": direction = "left"; break;
        }
        gp.ui.currentDialogue = Dialogues[dialogueindex];
    }

    public void update() {
        setAction();

        collisionOn = false;
        gp.cCheker.checkTile(this);
        gp.cCheker.checkObject(this, false);
        boolean contactPlayer = gp.cCheker.checkPlayer(this);
        gp.cCheker.checkEntity(this, gp.npc);
        gp.cCheker.checkEntity(this, gp.monster);
        gp.cCheker.checkTileswim(this, NPCcanSwim);

        if (this.type == 2 && contactPlayer == true) {
            if (gp.player.invincible == false) {
                gp.player.life -= 1;
                gp.player.invincible = true;
            }
        }

        // AFTER
        if (knockback == true) {
            collisionOn = false;
            gp.cCheker.checkTile(this);
            if (collisionOn == false) {
                worldX += knockbackX;
                worldY += knockbackY;
            }
            knockbackCounter++;
            if (knockbackCounter > 10) {
                knockback = false;
                knockbackCounter = 0;
                knockbackX = 0;
                knockbackY = 0;
            }
        } else if (collisionOn == false) {
            switch (direction) {
                case "up": worldY -= speed; break;
                case "down": worldY += speed; break;
                case "left": worldX -= speed; break;
                case "right": worldX += speed; break;
                case "nomove": break;
            }
        }

        spriteCounter++;
        if (spriteCounter > 6) {
            spriteNum = (spriteNum == 1) ? 2 : 1;
            spriteCounter = 0;
        }

        if (invincible == true) {
            invincibleCounter++;
            if (invincibleCounter > 30) {
                invincible = false;
                invincibleCounter = 0;
            }
        }
    }

    public void draw(Canvas canvas, Paint paint) {
        Bitmap image = null;
        double screenX = worldX - gp.unSeen.worldX + gp.unSeen.screenX;
        double screenY = worldY - gp.unSeen.worldY + gp.unSeen.screenY;

        if (worldX + gp.tileSize > gp.unSeen.worldX - gp.unSeen.screenX &&
                worldX - gp.tileSize < gp.unSeen.worldX + gp.unSeen.screenX &&
                worldY + gp.tileSize > gp.unSeen.worldY - gp.unSeen.screenY &&
                worldY - gp.tileSize < gp.unSeen.worldY + gp.unSeen.screenY) {

            switch (direction) {
                case "up":
                    image = (spriteNum == 1) ? up1 : up2; break;
                case "down":
                    image = (spriteNum == 1) ? down1 : down2; break;
                case "left":
                    image = (spriteNum == 1) ? left1 : left2; break;
                case "right":
                    image = (spriteNum == 1) ? right1 : right2; break;
                default:
                    image = down1; break;
            }

            if (invincible == true) {
                paint.setAlpha(128);
            }

            if (image != null) {
                canvas.drawBitmap(image, (float) screenX, (float) screenY, paint);
            }
            paint.setAlpha(255);
        }
    }

    public Bitmap setup(String imagePath, int width, int height) {
        UtilityTool uTool = new UtilityTool();
        Bitmap image = null;
        try {
            InputStream is = gp.getContext().getAssets().open(imagePath + ".png");
            image = BitmapFactory.decodeStream(is);
            image = uTool.scaleImage(image, width, height);
            is.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return image;
    }
}