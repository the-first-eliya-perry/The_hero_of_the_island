package com.example.theherooftheisland.entity;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;

import com.example.theherooftheisland.main.GameView;
import com.example.theherooftheisland.main.KeyHandler;
import com.example.theherooftheisland.object.OBJ_Shield;
import com.example.theherooftheisland.object.OBJ_Spear;
import com.example.theherooftheisland.object.OBJ_Sword;

public class Player extends Entity {

    Bitmap normal_spear, attack_spear_up, attack_spear_up1, attack_spear_up2, attack_spear_down,
            attack_spear_down1, attack_spear_down2, attack_spear_left, attack_spear_right, normal_sword;

    KeyHandler keyH;
    public int hasKey = 0;
    public boolean canSwim;
    public boolean traveler, thief, nomad;
    public boolean up, down, left, right;
    public boolean Event;

    // Cached sword bitmaps
    private Bitmap cachedSword = null;
    private float cachedSwordAngle = Float.NaN;
    private Bitmap cachedRestSwordLeft = null;
    private Bitmap cachedRestSwordRight = null;
    //megic shield
    public int magicShieldUses;
    public static final int MAGIC_SHIELD_MAX_USES = 5;

    public Player(GameView gp, KeyHandler keyH) {
        super(gp);
        this.keyH = keyH;
        nomad = true;
        // AFTER
        float s = gp.speedScale;
        solidArea = new RectF();
        solidArea.left = 8 * s;
        solidArea.top = 16 * s;
        solidAreaDefaultX = (int) solidArea.left;
        solidAreaDefaultY = (int) solidArea.top;
        solidArea.right = solidArea.left + 20 * s;
        solidArea.bottom = solidArea.top + 20 * s;

        attackArea = new RectF();
        attackArea.right = 36 * s;
        attackArea.bottom = 36 * s;

        Entity spear = new OBJ_Spear(gp);
        normal_spear = spear.image1;
        attack_spear_up = spear.image2;
        attack_spear_up1 = spear.image8;
        attack_spear_down = spear.image3;
        attack_spear_down1 = spear.image6;
        attack_spear_down2 = spear.image7;
        attack_spear_left = spear.image4;
        attack_spear_right = spear.image5;

        setDefaultValus();
        getPlayerImage();
    }

    public void setDefaultValus() {
        worldX = gp.tileSize * 25 - (gp.tileSize / 2);
        worldY = gp.tileSize * 25 - (gp.tileSize / 2);
        speed = 4 * gp.speedScale;
        diagnalspeed = 2.82842712475 * gp.speedScale;
        BoostTime = 0;
        maxLife = 4;
        stumina = 200;
        level = 0;
        dexterity = 1;
        magicShieldUses = 0;
        exp = 0;
        nextLevelExp = 1;
        coin = 0;
        currentWeapon = new OBJ_Sword(gp);
        attackValue = getAttack();
        currentShield = new OBJ_Shield(gp);
        defenseValue = getDefense();
        life = maxLife;
        direction = "down";
        lastDirectionX = "right";
        lastDirectionY = direction;
        lastDirection = direction;
    }

    public int getAttack() {
        return attack = strength * currentWeapon.attackValue;
    }

    private int getDefense() {
        return defense = dexterity * currentShield.defenseValue;
    }

    public void getPlayerImage() {
        up_right_1 = setup("red_guy/body_back_right_1", gp.tileSize, gp.tileSize);
        up_right_2 = setup("red_guy/body_back_right_2", gp.tileSize, gp.tileSize);
        up_left_1 = setup("red_guy/body_back_left_1", gp.tileSize, gp.tileSize);
        up_left_2 = setup("red_guy/body_back_left_2", gp.tileSize, gp.tileSize);
        left_1 = setup("red_guy/body_left_1", gp.tileSize, gp.tileSize);
        left_2 = setup("red_guy/body_left_2", gp.tileSize, gp.tileSize);
        right_1 = setup("red_guy/body_right_1", gp.tileSize, gp.tileSize);
        right_2 = setup("red_guy/body_right_2", gp.tileSize, gp.tileSize);

        head_up_right_1 = setup("red_guy/head_back_right_1", gp.tileSize, gp.tileSize);
        head_up_right_2 = setup("red_guy/head_back_right_2", gp.tileSize, gp.tileSize);
        head_up_left_1 = setup("red_guy/head_back_left_1", gp.tileSize, gp.tileSize);
        head_up_left_2 = setup("red_guy/head_back_left_2", gp.tileSize, gp.tileSize);
        head_right_1 = setup("red_guy/head_right_1", gp.tileSize, gp.tileSize);
        head_right_2 = setup("red_guy/head_right_2", gp.tileSize, gp.tileSize);
        head_left_1 = setup("red_guy/head_left_1", gp.tileSize, gp.tileSize);
        head_left_2 = setup("red_guy/head_left_2", gp.tileSize, gp.tileSize);
    }



    public void update() {
        System.out.println(lastDirection);
        if(exp >= nextLevelExp){
            level++;
            exp =- nextLevelExp;
            nextLevelExp =+ nextLevelExp;
        }
        normal_sword = currentWeapon.image1;
        if (attacking == true) {
            attacking();
        } else if (gp.isMoving) {
            // Set direction based on move angle for animation
            float angle = gp.moveAngle;
            if (angle > -Math.PI/4 && angle < Math.PI/4) {
                direction = "right";
                lastDirectionX = "right";
                lastDirection = "right";
            } else if (angle >= Math.PI/4 && angle < 3*Math.PI/4) {
                direction = "down";
                lastDirectionY = "down";
                lastDirection = "down";
            } else if (angle <= -Math.PI/4 && angle > -3*Math.PI/4) {
                direction = "up";
                lastDirectionY = "up";
                lastDirection = "up";
            } else {
                direction = "left";
                lastDirectionX = "left";
                lastDirection = "left";
            }
            keyH.rightPressed = (angle > -Math.PI/4 && angle < Math.PI/4);
            keyH.leftPressed = (Math.abs(angle) > 3*Math.PI/4);
            keyH.upPressed = (angle <= -Math.PI/4 && angle > -3*Math.PI/4);
            keyH.downPressed = (angle >= Math.PI/4 && angle < 3*Math.PI/4);

            collisionOn = false;
            swimOn = false;
            gp.cCheker.checkTile(this);
            gp.cCheker.checkTileswim(this, canSwim);

            int objIndex = gp.cCheker.checkObject(this, true);
            pickUpObject(objIndex);

            int npcIndex = gp.cCheker.checkEntity(this, gp.npc);
            interactNPC(npcIndex);

            int MonsterIndex = gp.cCheker.checkEntity(this, gp.monster);
            contactMonster(MonsterIndex);

            gp.eHandler.checkEvent();


            if (collisionOn == false && gp.keyH.E_Pressed == false) {
                if (gp.isMoving) {
                    double moveSpeed = keyH.CtrlPressed && stumina > 0 ? speed + 2 : speed;
                    worldX += Math.cos(gp.moveAngle) * moveSpeed;
                    worldY += Math.sin(gp.moveAngle) * moveSpeed;
                    if (keyH.CtrlPressed && stumina > 0) stumina -= 1;
                }
            }

            if (!keyH.CtrlPressed && stumina < 200) {
                stumina += 1;
            }

            gp.keyH.E_Pressed = false;

            spriteCounter++;
            if (spriteCounter > 6) {
                System.out.println("hi");
                spriteNum = (spriteNum == 1) ? 2 : 1;
                spriteCounter = 0;
            }
        } else {
            direction = "nomove";
            if (!keyH.CtrlPressed && stumina < 200) {
                stumina += 1;
            }
        }

        if (invincible == true) {
            invincibleCounter++;
            if (invincibleCounter > 60) {
                invincible = false;
                invincibleCounter = 0;
            }
        }
    }

    public boolean place() {
        boolean uotSide = false;
        double playerX = worldX;
        double playerY = worldY;
        if (playerX > gp.unSeen.worldX + gp.tileSize * 2 || playerX < gp.unSeen.worldX - gp.tileSize * 1) {
            uotSide = true;
        }
        if (playerY > gp.unSeen.worldY + gp.tileSize * 2 || playerY < gp.unSeen.worldY - gp.tileSize * 1) {
            uotSide = true;
        }
        return uotSide;
    }

    private void attacking() {
        spriteCounter++;
        if (spriteCounter <= 5) {
            spriteNum = 1;
        }
        if (spriteCounter > 5 && spriteCounter <= 25) {
            spriteNum = 2;

            double currentWorldX = worldX;
            double currentWorldY = worldY;
            float solidAreaWidth = solidArea.right - solidArea.left;
            float solidAreaHeight = solidArea.bottom - solidArea.top;

            double attackX = Math.cos(gp.attackAngle) * attackArea.right;
            double attackY = Math.sin(gp.attackAngle) * attackArea.bottom;
            worldX += attackX;
            worldY += attackY;

            solidArea.right = solidArea.left + attackArea.right;
            solidArea.bottom = solidArea.top + attackArea.bottom;

            int MonsterIndex = gp.cCheker.checkEntity(this, gp.monster);
            for (int i = 0; i < gp.monster.length; i++) {
                damageMonster(MonsterIndex);
            }
            worldX = currentWorldX;
            worldY = currentWorldY;
            solidArea.right = solidArea.left + solidAreaWidth;
            solidArea.bottom = solidArea.top + solidAreaHeight;
        }
        if (spriteCounter > 25) {
            spriteNum = 1;
            spriteCounter = 0;
            attacking = false;
        }
    }

    private void contactMonster(int i) {
        if (i != 999) {
            if (invincible == false) {
                if (magicShieldUses > 0) {
                    // Shield absorbs the hit
                    magicShieldUses--;
                    invincible = true;
                    gp.ui.showMessage("Magic shield blocked! (" + magicShieldUses + " left)");
                } else {
                    life -= 1;
                    invincible = true;
                    if (gp.monster[i] != null) {
                        double deltaX = gp.monster[i].worldX - worldX;
                        double deltaY = gp.monster[i].worldY - worldY;
                        double distance = Math.sqrt(deltaX * deltaX + deltaY * deltaY);
                        if (distance > 0) {
                            double knockbackForce = speed * 1.5;
                            gp.monster[i].knockbackX = (deltaX / distance) * knockbackForce;
                            gp.monster[i].knockbackY = (deltaY / distance) * knockbackForce;
                            gp.monster[i].knockback = true;
                            gp.monster[i].knockbackCounter = 0;
                        }
                    }
                }
            }
        }
    }

    private void damageMonster(int i) {
        if (i != 999) {
            if (gp.monster[i] != null) {
                if (gp.monster[i].invincible == false) {
                    gp.monster[i].life -= 1;
                    gp.monster[i].invincible = true;

                    // Knock monster back in attack direction
                    double knockbackForce = speed * 1.5;
                    gp.monster[i].knockbackX = Math.cos(gp.attackAngle) * knockbackForce;
                    gp.monster[i].knockbackY = Math.sin(gp.attackAngle) * knockbackForce;
                    gp.monster[i].knockback = true;
                    gp.monster[i].knockbackCounter = 0;

                    if (gp.monster[i].life <= 0) {
                        gp.deaths[i]++;
                        exp += gp.monster[i].exp;
                        coin += gp.monster[i].coin;
                        gp.monster[i] = null;
                    }
                }
            }
        }
    }

    private void interactNPC(int i) {
        if (i != 999) {
            if(gp.GameState == gp.PlayState){
                gp.LastGameState = "PlayState";
            }
            else if(gp.GameState == gp.HutState){
                gp.LastGameState = "HutState";
            }
            gp.GameState = gp.DialogueState;
            gp.npc[i].speak();
        }
    }

    public void pickUpObject(int i) {
        if (i != 999) {
            String objectName = gp.obj[i].name;
            switch (objectName) {
                case "key":
                    gp.playAS(1);
                    hasKey++;
                    gp.obj[i] = null;
                    gp.ui.showMessage("one more key!");
                    break;
                case "Door":
                    if (hasKey > 0) {
                        gp.playAS(3);
                        gp.obj[i] = null;
                        hasKey--;
                    }
                    break;
                case "Boots":
                    BoostTime += 200;
                    gp.playAS(2);
                    gp.obj[i] = null;
                    break;
                case "Chest":
                    break;
            }
        }
    }

    public static Bitmap rotateImage(Bitmap original, float angle) {
        if (original == null) return null;
        Matrix matrix = new Matrix();
        matrix.postRotate(angle, original.getWidth() / 2f, original.getHeight() / 2f);
        return Bitmap.createBitmap(original, 0, 0, original.getWidth(), original.getHeight(), matrix, true);
    }

    public void draw(Canvas canvas, Paint paint) {
        Bitmap image = null;
        Bitmap image1 = null;
        Bitmap image3 = null;
//        Bitmap image4 = null;
        image4 = currentShield.down1;

        int tempScreenX = (int) (worldX - gp.unSeen.worldX + gp.unSeen.screenX);
        int tempScreenY = (int) (worldY - gp.unSeen.worldY + gp.unSeen.screenY);
        int TooltempScreenX = tempScreenX;
        int TooltempScreenY = tempScreenY - (gp.tileSize / 2);

        image3 = normal_sword;


        switch (direction) {
            case "nomove":
                if (lastDirection.equals("right")) { image = right_1; image1 = head_right_1; }
                else if (lastDirection.equals("left")) { image = left_1; image1 = head_left_1; }
                else if (lastDirectionX.equals("left")) { image = up_left_1; image1 = head_up_left_1; }
                else if (lastDirectionX.equals("right")) { image = up_right_1; image1 = head_up_right_1; }
                break;
            case "up":
                if (gp.keyH.rightPressed) {
                    image = (spriteNum == 1) ? up_right_1 : up_right_2;
                    image1 = (spriteNum == 1) ? head_up_right_1 : head_up_right_2;
                    lastDirectionX = "right";
                } else if (gp.keyH.leftPressed) {
                    image = (spriteNum == 1) ? up_left_1 : up_left_2;
                    image1 = (spriteNum == 1) ? head_up_left_1 : head_up_left_2;
                    lastDirectionX = "left";
                } else if (lastDirectionX.equals("left")) {
                    image = (spriteNum == 1) ? up_left_1 : up_left_2;
                    image1 = (spriteNum == 1) ? head_up_left_1 : head_up_left_2;
                } else {
                    image = (spriteNum == 1) ? up_right_1 : up_right_2;
                    image1 = (spriteNum == 1) ? head_up_right_1 : head_up_right_2;
                    lastDirectionX = "right";
                }
                lastDirectionY = "up";
                lastDirection = "up";
                break;
            case "down":
                if (gp.keyH.rightPressed) {
                    image = (spriteNum == 1) ? right_1 : right_2;
                    image1 = (spriteNum == 1) ? head_right_1 : head_right_2;
                    lastDirectionX = "right";
                } else if (gp.keyH.leftPressed) {
                    image = (spriteNum == 1) ? left_1 : left_2;
                    image1 = (spriteNum == 1) ? head_left_1 : head_left_2;
                    lastDirectionX = "left";
                } else if (lastDirectionX.equals("left")) {
                    image = (spriteNum == 1) ? left_1 : left_2;
                    image1 = (spriteNum == 1) ? head_left_1 : head_left_2;
                } else {
                    image = (spriteNum == 1) ? right_1 : right_2;
                    image1 = (spriteNum == 1) ? head_right_1 : head_right_2;
                    lastDirectionX = "right";
                }
                lastDirectionY = "down";
                lastDirection = "down";
                break;
            case "left":
                image = (spriteNum == 1) ? left_1 : left_2;
                image1 = (spriteNum == 1) ? head_left_1 : head_left_2;
                lastDirectionX = "left";
                lastDirection = "left";
                break;
            case "right":
                image = (spriteNum == 1) ? right_1 : right_2;
                image1 = (spriteNum == 1) ? head_right_1 : head_right_2;
                lastDirectionX = "right";
                lastDirection = "right";
                break;
        }


    if (invincible) {
        paint.setAlpha(77);
    }
    if (image != null) {
        canvas.drawBitmap(image, tempScreenX, tempScreenY, paint);
    }
    if (image1 != null && lastDirectionY == "up") {
        canvas.drawBitmap(image1, tempScreenX, tempScreenY, paint);
    }

        if (!attacking && !gp.isAttacking) {
            // Sword resting on shoulder at 45 degrees
            if (image3 != null) {
                Bitmap swordToDraw;
                int swordX;
                int swordY = TooltempScreenY;

                if (lastDirectionX != null && lastDirectionX.equals("left")) {
                    if (cachedRestSwordLeft == null) cachedRestSwordLeft = rotateImage(image3, 45);
                    swordToDraw = cachedRestSwordLeft;
                    swordX = tempScreenX;
                } else {
                    if (cachedRestSwordRight == null) cachedRestSwordRight = rotateImage(image3, -45);
                    swordToDraw = cachedRestSwordRight;
                    swordX = tempScreenX - gp.tileSize / 3;
                }
                canvas.drawBitmap(swordToDraw, swordX, swordY, paint);
            }
        } else {
            // AIMING or ATTACKING - draw sword pointed in attack direction
            if (normal_sword != null) {
                float angleDegrees = (float) Math.toDegrees(gp.attackAngle);
                if (cachedSword == null || cachedSwordAngle != angleDegrees) {
                    cachedSword = rotateImage(normal_sword, angleDegrees + 90);
                    cachedSwordAngle = angleDegrees;
                }
                Bitmap swordToDraw = cachedSword;
                if (swordToDraw != null) {
                    int swordX = (int)(tempScreenX + Math.cos(gp.attackAngle) * gp.tileSize);
                    int swordY = (int)(tempScreenY + Math.sin(gp.attackAngle) * gp.tileSize);
                    canvas.drawBitmap(swordToDraw, swordX, swordY, paint);
                }
            }
        }

    if (image1 != null && lastDirectionY == "down") {
        canvas.drawBitmap(image1, tempScreenX, tempScreenY, paint);
    }
    if (image4 != null) {
        canvas.drawBitmap(image4, tempScreenX, tempScreenY, paint);
    }
    // Reset alpha
        paint.setAlpha(255);
    }
}