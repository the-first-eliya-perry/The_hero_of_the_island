package com.example.theherooftheisland.main;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;

import com.example.theherooftheisland.entity.Entity;
import com.example.theherooftheisland.object.OBJ_Heart;

public class UI {

    GameView gp;
    Paint paint;
    Bitmap heart_full, heart_half, heart_blank;
    public boolean messageOn = false;
    public String message = "";
    int messageCounter = 0;
    public boolean gameFinnished = false;
    public String currentDialogue = "";
    public int comandNum = 0;
    public int titleScreenState = 0;
    // Store menu item positions for touch detection
    public float[] menuItemY = new float[4];
    public float menuItemHeight = 0;
    // Scale factor based on screen size
    float scale;

    public String confirmMessage = "";
    public float confirmYesLeft, confirmYesRight, confirmYesTop, confirmYesBottom;
    public float confirmNoLeft, confirmNoRight, confirmNoTop, confirmNoBottom;
    // Shop button bounds for touch detection
    public float[] shopItemTop = new float[3];
    public float[] shopItemBottom = new float[3];
    public float shopItemLeft, shopItemRight;
    public int[] shopPrices = {5, 8, 4}; // max life, magic shield, speed
    public UI(GameView gp) {
        this.gp = gp;
        paint = new Paint();
        paint.setAntiAlias(true);

        // Calculate scale based on screen width
        // 768 was the original screen width
        scale = gp.screenWidth / 768f;

        Entity heart = new OBJ_Heart(gp);
        heart_full = heart.image1;
        heart_half = heart.image2;
        heart_blank = heart.image3;
    }

    public void showMessage(String text) {
        message = text;
        messageOn = true;
    }

    public void draw(Canvas canvas) {
        paint.setTypeface(Typeface.DEFAULT);
        paint.setColor(Color.WHITE);

        if (gp.GameState == gp.titleState) {
            drawTitleScreen(canvas);
        }
        if (gp.GameState == gp.PlayState || gp.GameState == gp.WaitState) {
            drawPlayerLife(canvas);
            drawCharacterButton(canvas);
            if (gp.player.life <= 0) {
                gp.GameState = gp.DeathState;
                gp.stopMusic();
            }
        }
        if (gp.GameState == gp.PauseState) {
            drawPauseScreen(canvas);
        }
        if (gp.GameState == gp.DialogueState) {
            drawDialogueScreen(canvas);
        }
        if (gp.GameState == gp.CharacterState) {
            drawCharacterScreen(canvas);
        }
        if (gp.GameState == gp.DeathState) {
            drawDeathScreen(canvas);
        }
        if (gp.GameState == gp.ConfirmState) {
            drawConfirmScreen(canvas);
        }
        if (gp.GameState == gp.ShopState) {
            drawShopScreen(canvas);
        }
    }

    private void drawShopScreen(Canvas canvas) {
        // Background window
        int x = gp.tileSize;
        int y = gp.tileSize;
        int width = gp.screenWidth - gp.tileSize * 2;
        int height = gp.screenHeight - gp.tileSize * 2;
        drawSubWindow(canvas, x, y, width, height);

        // Title
        paint.setColor(Color.WHITE);
        paint.setTextSize(50f * scale);
        paint.setTypeface(Typeface.DEFAULT_BOLD);
        paint.setTextAlign(Paint.Align.CENTER);
        canvas.drawText("Old Man's Shop", gp.screenWidth / 2f, y + gp.tileSize * 1.2f, paint);

        // Coins display
        paint.setTextSize(35f * scale);
        paint.setColor(Color.YELLOW);
        canvas.drawText("Coins: " + gp.player.coin, gp.screenWidth / 2f, y + gp.tileSize * 2.2f, paint);

        // Items
        String[] itemNames = {"Max Life +1", "Magic Shield (" + gp.player.MAGIC_SHIELD_MAX_USES + " uses)", "Speed Boost"};
        String[] itemDescs = {"Increase your max hearts", "Block damage " + gp.player.MAGIC_SHIELD_MAX_USES + " times", "Permanently move faster"};

        shopItemLeft = gp.tileSize * 1.5f;
        shopItemRight = gp.screenWidth - gp.tileSize * 1.5f;
        float itemY = y + gp.tileSize * 3.2f;
        float itemHeight = gp.tileSize * 2.5f;

        for (int i = 0; i < itemNames.length; i++) {
            shopItemTop[i] = itemY;
            shopItemBottom[i] = itemY + itemHeight;

            // Item background
            paint.setColor(Color.argb(150, 50, 50, 80));
            canvas.drawRoundRect(new RectF(shopItemLeft, itemY, shopItemRight, itemY + itemHeight), 15, 15, paint);

            // Item name
            paint.setColor(Color.WHITE);
            paint.setTextSize(38f * scale);
            paint.setTextAlign(Paint.Align.LEFT);
            canvas.drawText(itemNames[i], shopItemLeft + 20, itemY + gp.tileSize, paint);

            // Item description
            paint.setColor(Color.LTGRAY);
            paint.setTextSize(28f * scale);
            canvas.drawText(itemDescs[i], shopItemLeft + 20, itemY + gp.tileSize * 1.7f, paint);

            // Price
            paint.setColor(Color.YELLOW);
            paint.setTextSize(38f * scale);
            paint.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText(shopPrices[i] + " coins", shopItemRight - 20, itemY + gp.tileSize, paint);

            // Can't afford indicator
            if (gp.player.coin < shopPrices[i]) {
                paint.setColor(Color.argb(120, 0, 0, 0));
                canvas.drawRoundRect(new RectF(shopItemLeft, itemY, shopItemRight, itemY + itemHeight), 15, 15, paint);
                paint.setColor(Color.RED);
                paint.setTextSize(28f * scale);
                paint.setTextAlign(Paint.Align.CENTER);
                canvas.drawText("Not enough coins", gp.screenWidth / 2f, itemY + itemHeight / 2f + 10, paint);
            }

            itemY += itemHeight + 20;
        }

        // Close button
        paint.setColor(Color.argb(200, 150, 0, 0));
        float closeBtnTop = gp.screenHeight - gp.tileSize * 2f;
        float closeBtnBottom = gp.screenHeight - gp.tileSize * 0.5f;
        canvas.drawRoundRect(new RectF(shopItemLeft, closeBtnTop, shopItemRight, closeBtnBottom), 15, 15, paint);
        paint.setColor(Color.WHITE);
        paint.setTextSize(38f * scale);
        paint.setTextAlign(Paint.Align.CENTER);
        canvas.drawText("LEAVE SHOP", gp.screenWidth / 2f, closeBtnBottom - gp.tileSize * 0.3f, paint);

        paint.setTextAlign(Paint.Align.LEFT);
    }

    private void drawPlayerLife(Canvas canvas) {
        int x = gp.tileSize / 2;
        int y = gp.tileSize / 2;
        int i = 0;

        // Draw blank hearts
        while (i < gp.player.maxLife / 2) {
            if (heart_blank != null)
                canvas.drawBitmap(heart_blank, x, y, paint);
            i++;
            x += gp.tileSize;
        }

        x = gp.tileSize / 2;
        y = gp.tileSize / 2;
        i = 0;

        // Draw current life
        while (i < gp.player.life) {
            if (heart_half != null)
                canvas.drawBitmap(heart_half, x, y, paint);
            i++;
            if (i < gp.player.life) {
                if (heart_full != null)
                    canvas.drawBitmap(heart_full, x, y, paint);
                i++;
                x += gp.tileSize;
            }
        }
    }

    private void drawTitleScreen(Canvas canvas) {
        if (titleScreenState == 0) {
            // Background
            paint.setColor(Color.rgb(70, 100, 80));
            canvas.drawRect(0, 0, gp.screenWidth, gp.screenHeight, paint);

            // Title
            paint.setTypeface(Typeface.DEFAULT_BOLD);
            paint.setTextSize(75f * scale);
            String text = "The great adventure!";
            float x = getXforCenteredText(text);
            float y = gp.screenHeight * 0.2f;

            // Shadow
            paint.setColor(Color.BLACK);
            canvas.drawText(text, x + 7, y + 7, paint);

            // Title text
            paint.setColor(Color.WHITE);
            canvas.drawText(text, x, y, paint);

            // Player image
            if (gp.player.nomove != null) {
                x = gp.screenWidth / 2f - gp.tileSize;
                y += gp.tileSize * 2;
                canvas.drawBitmap(gp.player.nomove, x, y, paint);
            }

            // Menu items
            paint.setTextSize(45f * scale);
            paint.setTypeface(Typeface.DEFAULT_BOLD);
            String[] menuItems = {"NEW GAME", "LOAD GAME", "QUIT"};
            y = gp.screenHeight * 0.6f;

            // AFTER - main menu loop
            menuItemHeight = gp.tileSize * 3f;
            for (int i = 0; i < menuItems.length; i++) {
                menuItemY[i] = y;  // save position!
                text = menuItems[i];
                x = getXforCenteredText(text);
                paint.setColor(Color.BLACK);
                canvas.drawText(text, x + 3, y + 3, paint);
                paint.setColor(Color.WHITE);
                canvas.drawText(text, x, y, paint);
                if (comandNum == i) {
                    canvas.drawText(">", x - gp.tileSize, y, paint);
                }
                y += menuItemHeight;
            }

        } else if (titleScreenState == 1) {
            // Character selection screen
            paint.setColor(Color.rgb(70, 100, 80));
            canvas.drawRect(0, 0, gp.screenWidth, gp.screenHeight, paint);

            paint.setTextSize(50f * scale);
            paint.setTypeface(Typeface.DEFAULT_BOLD);
            String text = "Choose your character";
            float x = getXforCenteredText(text);
            float y = gp.screenHeight * 0.15f;

            paint.setColor(Color.BLACK);
            canvas.drawText(text, x + 3, y + 3, paint);
            paint.setColor(Color.WHITE);
            canvas.drawText(text, x, y, paint);

            String[] classes = {"nomad", "traveler", "thief", "BACK"};
            y = gp.screenHeight * 0.35f;
            paint.setTextSize(45f * scale);

            // AFTER - character selection loop
            menuItemHeight = gp.screenHeight * 0.13f;
            for (int i = 0; i < classes.length; i++) {
                menuItemY[i] = y;  // save position!
                text = classes[i];
                x = getXforCenteredText(text);
                paint.setColor(Color.BLACK);
                canvas.drawText(text, x + 3, y + 3, paint);
                paint.setColor(Color.WHITE);
                canvas.drawText(text, x, y, paint);
                if (comandNum == i) {
                    canvas.drawText(">", x - gp.tileSize, y, paint);
                }
                y += menuItemHeight;
            }
        }
    }

    private void drawPauseScreen(Canvas canvas) {
        paint.setColor(Color.WHITE);
        paint.setTextSize(80f * scale);
        paint.setTypeface(Typeface.DEFAULT_BOLD);
        String text = "PAUSED";
        float x = getXforCenteredText(text);
        float y = gp.screenHeight / 2f;
        canvas.drawText(text, x, y, paint);
    }

    private void drawDialogueScreen(Canvas canvas) {
        int x = gp.tileSize * 2;
        int y = gp.screenHeight - gp.tileSize * 5;
        int width = gp.screenWidth - (gp.tileSize * 4);
        int height = gp.tileSize * 4;
        drawSubWindow(canvas, x, y, width, height);

        paint.setColor(Color.WHITE);
        paint.setTextSize(40f * scale);
        paint.setTypeface(Typeface.DEFAULT);
        x += gp.tileSize;
        y += gp.tileSize;

        for (String line : currentDialogue.split("\n")) {
            canvas.drawText(line, x, y, paint);
            y += 60 * scale;
        }
    }

    private void drawDeathScreen(Canvas canvas) {
        // Dark overlay covering whole screen
        paint.setColor(Color.argb(200, 0, 0, 0));
        canvas.drawRect(0, 0, gp.screenWidth, gp.screenHeight, paint);

        // "YOU DIED" text in the middle
        paint.setColor(Color.RED);
        paint.setTypeface(Typeface.DEFAULT_BOLD);
        paint.setTextSize(80f * scale);
        paint.setTextAlign(Paint.Align.CENTER);
        canvas.drawText("YOU DIED", gp.screenWidth / 2f, gp.screenHeight / 2f, paint);

        // Back to title button
        paint.setColor(Color.argb(180, 100, 0, 0));
        canvas.drawRoundRect(new RectF(
                gp.screenWidth / 2f - gp.tileSize * 3,
                gp.screenHeight / 2f + gp.tileSize,
                gp.screenWidth / 2f + gp.tileSize * 3,
                gp.screenHeight / 2f + gp.tileSize * 2 + 20
        ), 20, 20, paint);

        paint.setColor(Color.WHITE);
        paint.setTextSize(40f * scale);
        canvas.drawText("BACK TO MENU", gp.screenWidth / 2f,
                gp.screenHeight / 2f + gp.tileSize * 2, paint);

        paint.setTextAlign(Paint.Align.LEFT);
    }

    private void drawCharacterScreen(Canvas canvas) {
        final int frameX = gp.tileSize;
        final int frameY = gp.tileSize;
        final int frameWidth = gp.tileSize * 6;
        final int frameHeight = gp.tileSize * 10;
        drawSubWindow(canvas, frameX, frameY, frameWidth, frameHeight);

        // EXIT BUTTON - top right
        paint.setColor(Color.argb(180, 180, 0, 0));
        canvas.drawRoundRect(new RectF(
                gp.screenWidth - gp.tileSize * 2 - 10,
                10,
                gp.screenWidth - 10,
                gp.tileSize + 10
        ), 15, 15, paint);

        paint.setColor(Color.WHITE);
        paint.setTextSize(35f * scale);
        paint.setTypeface(Typeface.DEFAULT_BOLD);
        paint.setTextAlign(Paint.Align.CENTER);
        canvas.drawText("X", gp.screenWidth - gp.tileSize - 10, gp.tileSize - 5, paint);
        paint.setTextAlign(Paint.Align.LEFT);

        // rest of the method stays the same...
        int textX = frameX + gp.tileSize / 2;
        int textY = frameY + gp.tileSize;
        final int lineHeight = (int)(36 * scale);

        String[] labels = {"Level", "Life", "Strength", "shield",
                "Attack", "Exp", "Next Level", "Coin"};

        for (String label : labels) {
            canvas.drawText(label, textX, textY, paint);
            textY += lineHeight;
        }

        int tailX = (frameX + frameWidth) - 50;
        textY = frameY + gp.tileSize;

        String[] values = {
                String.valueOf(gp.player.level),
                gp.player.life + "/" + gp.player.maxLife,
                String.valueOf(gp.player.strength),
                String.valueOf(gp.player.magicShieldUses),
                String.valueOf(gp.player.attack),
                String.valueOf(gp.player.exp),
                String.valueOf(gp.player.nextLevelExp),
                String.valueOf(gp.player.coin)
        };

        for (String value : values) {
            float vx = getXforAlignToRightText(value, tailX);
            canvas.drawText(value, vx, textY, paint);
            textY += lineHeight;
        }

        if (gp.player.currentWeapon.down1 != null) {
            canvas.drawBitmap(gp.player.currentWeapon.down1, tailX - gp.tileSize, textY - 14, paint);
        }
        textY += gp.tileSize;
        if (gp.player.currentShield.down1 != null) {
            canvas.drawBitmap(gp.player.currentShield.down1, tailX - gp.tileSize, textY - 14, paint);
        }
    }
    private void drawConfirmScreen(Canvas canvas) {
        int x = gp.tileSize * 3;
        int y = gp.screenHeight / 2 - gp.tileSize * 2;
        int width = gp.screenWidth - gp.tileSize * 6;
        int height = gp.tileSize * 5;
        drawSubWindow(canvas, x, y, width, height);

        // Message
        paint.setColor(Color.WHITE);
        paint.setTextSize(40f * scale);
        paint.setTypeface(Typeface.DEFAULT_BOLD);
        paint.setTextAlign(Paint.Align.CENTER);
        canvas.drawText(confirmMessage, gp.screenWidth / 2f, y + gp.tileSize * 1.5f, paint);

        // YES button
        confirmYesLeft   = gp.screenWidth / 2f - gp.tileSize * 3;
        confirmYesRight  = gp.screenWidth / 2f - gp.tileSize / 2f;
        confirmYesTop    = y + gp.tileSize * 2.5f;
        confirmYesBottom = y + gp.tileSize * 3.5f;

        paint.setColor(Color.argb(200, 0, 130, 0));
        canvas.drawRoundRect(new RectF(confirmYesLeft, confirmYesTop, confirmYesRight, confirmYesBottom), 20, 20, paint);
        paint.setColor(Color.WHITE);
        canvas.drawText("YES", (confirmYesLeft + confirmYesRight) / 2f, confirmYesBottom - gp.tileSize * 0.2f, paint);

        // NO button
        confirmNoLeft   = gp.screenWidth / 2f + gp.tileSize / 2f;
        confirmNoRight  = gp.screenWidth / 2f + gp.tileSize * 3;
        confirmNoTop    = y + gp.tileSize * 2.5f;
        confirmNoBottom = y + gp.tileSize * 3.5f;

        paint.setColor(Color.argb(200, 150, 0, 0));
        canvas.drawRoundRect(new RectF(confirmNoLeft, confirmNoTop, confirmNoRight, confirmNoBottom), 20, 20, paint);
        paint.setColor(Color.WHITE);
        canvas.drawText("NO", (confirmNoLeft + confirmNoRight) / 2f, confirmNoBottom - gp.tileSize * 0.2f, paint);

        paint.setTextAlign(Paint.Align.LEFT);
    }

    public void  drawHutScreen(){
        gp.tileM.loadMap("maps/new.txt");
    }
    public void drawSubWindow(Canvas canvas, int x, int y, int width, int height) {
        paint.setColor(Color.argb(170, 0, 0, 0));
        canvas.drawRoundRect(new RectF(x, y, x + width, y + height), 25, 25, paint);

        paint.setColor(Color.rgb(225, 225, 225));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(5);
        canvas.drawRoundRect(new RectF(x + 5, y + 5, x + width - 10, y + height - 10), 25, 25, paint);
        paint.setStyle(Paint.Style.FILL);
    }

    private float getXforCenteredText(String text) {
        float length = paint.measureText(text);
        return gp.screenWidth / 2f - length / 2f;
    }

    private float getXforAlignToRightText(String text, int tailX) {
        float length = paint.measureText(text);
        return tailX - length;
    }

    public void drawCharacterButton(Canvas canvas) {
        // Character button - top left
        paint.setColor(Color.argb(180, 0, 0, 0));
        canvas.drawRoundRect(new RectF(
                10,
                gp.tileSize + 20,
                gp.tileSize * 2 + 10,
                gp.tileSize * 2 + 20
        ), 15, 15, paint);

        paint.setColor(Color.WHITE);
        paint.setTextSize(35f * scale);
        paint.setTypeface(Typeface.DEFAULT_BOLD);
        paint.setTextAlign(Paint.Align.CENTER);
        canvas.drawText("C", gp.tileSize + 10, gp.tileSize * 2, paint);
        paint.setTextAlign(Paint.Align.LEFT);
    }
}