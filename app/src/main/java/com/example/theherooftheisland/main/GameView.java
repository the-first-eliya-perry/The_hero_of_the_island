package com.example.theherooftheisland.main;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.DisplayMetrics;
import android.view.SurfaceHolder;
import android.view.SurfaceView;

import com.example.theherooftheisland.entity.Entity;
import com.example.theherooftheisland.entity.Player;
import com.example.theherooftheisland.entity.UnSee;
import com.example.theherooftheisland.tile.TileManager;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class GameView extends SurfaceView implements Runnable {

    // SCREEN SETTINGS
    final int originalTileSize = 32;
    final int scale = 3;
    public final int tileSize = originalTileSize * scale;
    public float speedScale;
    public final int maxScreenCol = 16;
    public final int maxScreenRow = 12;
    public int screenWidth;
    public int screenHeight;

    // WORLD SETTINGS
    public int maxWorldCol = 50;
    public int maxWorldRow = 50;
    public int worldWidth;
    public int worldHeight;

    // FPS
    int FPS = 60;

    // SYSTEM
    public TileManager tileM;
    public KeyHandler keyH;
    public Sound music;
    public Sound se;
    public CollisionCheker cCheker;
    public AssetSetter aSetter;
    public UI ui;
    public EventHandler eHandler;
    SurfaceHolder holder;
    Thread gameThread;
    Paint paint;

    // ENTITIES
    public Player player;
    public UnSee unSeen;
    public Entity obj[] = new Entity[10];
    public Entity npc[] = new Entity[10];
    public Entity monster[] = new Entity[10];
    public int deaths[] = new int[monster.length];
    public ArrayList<Entity> entityList = new ArrayList<>();
    public RadesSystem rades = new RadesSystem(this);

    // GAME STATE
    public int GameState;
    public String LastGameState = null;
    public final int titleState = 0;
    public final int PlayState = 1;
    public final int PauseState = 2;
    public final int DialogueState = 3;
    public final int CharacterState = 4;
    public final int DeathState = 5;
    public final int HutState = 6;
    public final int WaitState = 7;
    public final int ConfirmState = 8;
    public final int ShopState = 9;

    // DIALOGUE
    public boolean EndingDialogue = false;

    // JOYSTICK
    float joystickBaseX, joystickBaseY;
    float joystickHandleX, joystickHandleY;
    float joystickRadius = 150f;
    float handleRadius = 75f;
    public boolean joystickActive = false;
    public int joystickPointerID = -1;
    public float moveAngle = 0f;
    public boolean isMoving = false;

    // ATTACK JOYSTICK
    float attackJoystickBaseX, attackJoystickBaseY;
    float attackJoystickHandleX, attackJoystickHandleY;
    boolean attackJoystickActive = false;
    int attackJoystickPointerID = -1;
    public float attackAngle = 0f;
    public boolean isAttacking = false;

    // Character button area
    final float charBtnLeft = 10;
    final float charBtnTop = tileSize + 20;
    final float charBtnRight = tileSize * 2 + 10;
    final float charBtnBottom = tileSize * 2 + 20;

    public GameView(Context context) {
        super(context);

        // Get actual screen size
        DisplayMetrics metrics = context.getResources().getDisplayMetrics();
        screenWidth = metrics.widthPixels;
        screenHeight = metrics.heightPixels;
        worldWidth = tileSize * maxWorldCol;
        worldHeight = tileSize * maxWorldRow;

        speedScale = screenWidth / 768f;

        holder = getHolder();
        paint = new Paint();



        setupGame();
    }

    public void setupGame() {
        // Initialize everything inside constructor
        maxWorldCol = 50;
        maxWorldRow = 50;
        worldWidth = tileSize * maxWorldCol;
        worldHeight = tileSize * maxWorldRow;
        keyH = new KeyHandler(this);
        music = new Sound(getContext());
        se = new Sound(getContext());
        tileM = new TileManager(this);
        cCheker = new CollisionCheker(this);
        aSetter = new AssetSetter(this);
        ui = new UI(this);
        eHandler = new EventHandler(this);
        player = new Player(this, keyH);
        unSeen = new UnSee(this, keyH);

        aSetter.setObject();
        aSetter.setNPC();
        //aSetter.setMonster();
        GameState = titleState;
    }

    public void startGameThread() {
        gameThread = new Thread(this);
        gameThread.start();
    }

    @Override
    public void run() {
        double drawInterval = 1000000000 / FPS;
        double nextDrawTime = System.nanoTime() + drawInterval;

        while (gameThread != null) {
            update();
            draw();

            try {
                double remainingTime = nextDrawTime - System.nanoTime();
                remainingTime = remainingTime / 1000000;
                if (remainingTime < 0) remainingTime = 0;
                Thread.sleep((long) remainingTime);
                nextDrawTime += drawInterval;
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public void update() {
        System.out.println(GameState);
        //System.out.println((player.worldX/tileSize) + "" + (player.worldY/tileSize));
        if (GameState == PlayState) {
            player.update();
            unSeen.update();
       //     aSetter.update();

            for (int i = 0; i < npc.length; i++) {
                if (npc[i] != null) npc[i].update();
            }
            for (int i = 0; i < monster.length; i++) {
                if (monster[i] != null) monster[i].update();
            }
            if(rades.radeOver()){
                GameState = WaitState;
                rades.in_wait = true;
                tileM.loadMap("maps/ranks.txt");
            }
        }
        if(GameState == HutState){
            player.update();
            unSeen.update();
            //     aSetter.update();

            for (int i = 0; i < npc.length; i++) {
                if (npc[i] != null) npc[i].update();
            }
            for (int i = 0; i < monster.length; i++) {
                if (monster[i] != null) monster[i].update();
            }
        }
        if(GameState == WaitState){
            player.update();
            unSeen.update();

            for (int i = 0; i < npc.length; i++) {
                if (npc[i] != null) npc[i].update();
            }
        }
    }

    public void draw() {
        if (holder.getSurface().isValid()) {
            Canvas canvas = holder.lockCanvas();

            if (canvas != null) {
                canvas.drawColor(android.graphics.Color.BLACK);

                if (GameState == titleState) {
                    ui.draw(canvas);
                } else {
                    tileM.draw(canvas, paint);

                    entityList.add(player);
                    for (int i = 0; i < npc.length; i++) {
                        if (npc[i] != null) entityList.add(npc[i]);
                    }
                    for (int i = 0; i < obj.length; i++) {
                        if (obj[i] != null) entityList.add(obj[i]);
                    }
                    for (int i = 0; i < monster.length; i++) {
                        if (monster[i] != null) entityList.add(monster[i]);
                    }

                    Collections.sort(entityList, new Comparator<Entity>() {
                        @Override
                        public int compare(Entity e1, Entity e2) {
                            return Integer.compare((int) e1.worldY, (int) e2.worldY);
                        }
                    });

                    for (int i = 0; i < entityList.size(); i++) {
                        entityList.get(i).draw(canvas, paint);
                    }
                    entityList.clear();
                    ui.draw(canvas);
                }
                // Draw joystick
                if (GameState == PlayState || GameState == HutState || GameState == WaitState) {
                    drawJoystick(canvas);
                }
                holder.unlockCanvasAndPost(canvas);
            }
        }
    }

    private void buyItem(int itemIndex) {
        int[] prices = ui.shopPrices;
        if (player.coin < prices[itemIndex]) return; // can't afford

        switch (itemIndex) {
            case 0: // Max Life +1
                player.coin -= prices[0];
                player.maxLife += 2; // +2 because life is stored as half-hearts
                player.life = player.maxLife;
                break;
            case 1: // Magic Shield
                player.coin -= prices[1];
                player.magicShieldUses = Player.MAGIC_SHIELD_MAX_USES;
                break;
            case 2: // Speed Boost
                player.coin -= prices[2];
                player.speed += 1 * speedScale;
                break;
        }
    }
    private void drawJoystick(Canvas canvas) {
        Paint joystickPaint = new Paint();
        joystickPaint.setAntiAlias(true);

        if (joystickActive) {
            // Movement joystick base
            joystickPaint.setColor(android.graphics.Color.argb(100, 255, 255, 255));
            canvas.drawCircle(joystickBaseX, joystickBaseY, joystickRadius, joystickPaint);
            // Movement joystick handle
            joystickPaint.setColor(android.graphics.Color.argb(200, 255, 255, 255));
            canvas.drawCircle(joystickHandleX, joystickHandleY, handleRadius, joystickPaint);
        }

        if (attackJoystickActive) {
            // Attack joystick base
            joystickPaint.setColor(android.graphics.Color.argb(100, 255, 100, 100));
            canvas.drawCircle(attackJoystickBaseX, attackJoystickBaseY, joystickRadius, joystickPaint);
            // Attack joystick handle
            joystickPaint.setColor(android.graphics.Color.argb(200, 255, 100, 100));
            canvas.drawCircle(attackJoystickHandleX, attackJoystickHandleY, handleRadius, joystickPaint);
        }
    }

    @Override
    public boolean onTouchEvent(android.view.MotionEvent event) {
        int action = event.getActionMasked();
        int pointerIndex = event.getActionIndex();
        int pointerID = event.getPointerId(pointerIndex);
        float touchX = event.getX(pointerIndex);
        float touchY = event.getY(pointerIndex);

        switch (action) {
            case android.view.MotionEvent.ACTION_DOWN:
            case android.view.MotionEvent.ACTION_POINTER_DOWN:
                if (GameState == titleState) {
                    for (int i = 0; i < ui.menuItemY.length; i++) {
                        if (touchY >= ui.menuItemY[i] - ui.menuItemHeight &&
                                touchY <= ui.menuItemY[i] + ui.menuItemHeight) {
                            ui.comandNum = i;
                            keyH.onButtonPressed("enter");
                            break;
                        }
                    }
                } else if (GameState == PlayState || GameState == HutState || GameState == WaitState) {
                    if (touchX >= charBtnLeft && touchX <= charBtnRight &&
                            touchY >= charBtnTop && touchY <= charBtnBottom) {
                        GameState = CharacterState;
                    } else if (touchX < screenWidth / 2f &&
                            !(touchX >= charBtnLeft && touchX <= charBtnRight &&
                                    touchY >= charBtnTop && touchY <= charBtnBottom)) {
                        joystickActive = true;
                        joystickPointerID = pointerID;
                        joystickBaseX = touchX;
                        joystickBaseY = touchY;
                        joystickHandleX = touchX;
                        joystickHandleY = touchY;
                    } else if (touchX >= screenWidth / 2f) {
                        attackJoystickActive = true;
                        attackJoystickPointerID = pointerID;
                        attackJoystickBaseX = touchX;
                        attackJoystickBaseY = touchY;
                        attackJoystickHandleX = touchX;
                        attackJoystickHandleY = touchY;
                        isAttacking = true;
                        keyH.onButtonPressed("attack");
                    }
                } else if (GameState == DialogueState) {
                    keyH.onButtonPressed("enter");
                } else if (GameState == PauseState) {
                    keyH.onButtonPressed("pause");
                } else if (GameState == CharacterState) {
                    if (touchX >= screenWidth - tileSize * 2 - 10 &&
                            touchX <= screenWidth - 10 &&
                            touchY >= 10 &&
                            touchY <= tileSize + 10) {
                        GameState = PlayState;
                    }
                } else if (GameState == DeathState) {
                    if (touchY >= screenHeight / 2f + tileSize &&
                            touchY <= screenHeight / 2f + tileSize * 2 + 20 &&
                            touchX >= screenWidth / 2f - tileSize * 3 &&
                            touchX <= screenWidth / 2f + tileSize * 3) {
                        for (int i = 0; i < npc.length; i++) npc[i] = null;
                        for (int i = 0; i < monster.length; i++) monster[i] = null;
                        stopMusic();
                        setupGame();
                    }
                } else if (GameState == ConfirmState) {
                    // YES button
                    if (touchX >= ui.confirmYesLeft && touchX <= ui.confirmYesRight &&
                            touchY >= ui.confirmYesTop && touchY <= ui.confirmYesBottom) {
                        stopMusic();
                        setupGame();
                    }
                    // NO button
                    else if (touchX >= ui.confirmNoLeft && touchX <= ui.confirmNoRight &&
                            touchY >= ui.confirmNoTop && touchY <= ui.confirmNoBottom) {
                        player.worldY += tileSize * 2; // nudge player away from bed
                        GameState = HutState;
                    }
                } else if (GameState == ShopState) {
            float closeBtnTop = screenHeight - tileSize * 2f;
            float closeBtnBottom = screenHeight - tileSize * 0.5f;

            // Check leave button
            if (touchY >= closeBtnTop && touchY <= closeBtnBottom) {
                GameState = HutState;
            }
            // Check item buttons
            else {
                for (int i = 0; i < 3; i++) {
                    if (touchY >= ui.shopItemTop[i] && touchY <= ui.shopItemBottom[i] &&
                            touchX >= ui.shopItemLeft && touchX <= ui.shopItemRight) {
                        buyItem(i);
                        break;
                    }
                }
            }
        }

            case android.view.MotionEvent.ACTION_MOVE:
                for (int i = 0; i < event.getPointerCount(); i++) {
                    int pid = event.getPointerId(i);
                    float mx = event.getX(i);
                    float my = event.getY(i);

                    // FIX: added parentheses around the OR conditions
                    if (pid == joystickPointerID && joystickActive &&
                            (GameState == PlayState || GameState == HutState || GameState == WaitState)) {
                        float deltaX = mx - joystickBaseX;
                        float deltaY = my - joystickBaseY;
                        float distance = (float) Math.sqrt(deltaX * deltaX + deltaY * deltaY);

                        if (distance > joystickRadius) {
                            deltaX = deltaX / distance * joystickRadius;
                            deltaY = deltaY / distance * joystickRadius;
                        }

                        joystickHandleX = joystickBaseX + deltaX;
                        joystickHandleY = joystickBaseY + deltaY;

                        float threshold = joystickRadius * 0.3f;
                        if (distance > threshold) {
                            isMoving = true;
                            moveAngle = (float) Math.atan2(deltaY, deltaX);
                            if (Math.abs(deltaX) > Math.abs(deltaY)) {
                                keyH.leftPressed = deltaX < 0;
                                keyH.rightPressed = deltaX > 0;
                                keyH.upPressed = false;
                                keyH.downPressed = false;
                            } else {
                                keyH.upPressed = deltaY < 0;
                                keyH.downPressed = deltaY > 0;
                                keyH.leftPressed = false;
                                keyH.rightPressed = false;
                            }
                        } else {
                            isMoving = false;
                            keyH.upPressed = false;
                            keyH.downPressed = false;
                            keyH.leftPressed = false;
                            keyH.rightPressed = false;
                        }
                    }

                    if (pid == attackJoystickPointerID && attackJoystickActive &&
                            (GameState == PlayState || GameState == HutState || GameState == WaitState)) {
                        float deltaX = mx - attackJoystickBaseX;
                        float deltaY = my - attackJoystickBaseY;
                        float distance = (float) Math.sqrt(deltaX * deltaX + deltaY * deltaY);

                        if (distance > joystickRadius) {
                            deltaX = deltaX / distance * joystickRadius;
                            deltaY = deltaY / distance * joystickRadius;
                        }

                        attackJoystickHandleX = attackJoystickBaseX + deltaX;
                        attackJoystickHandleY = attackJoystickBaseY + deltaY;

                        float threshold = joystickRadius * 0.3f;
                        if (distance > threshold) {
                            attackAngle = (float) Math.atan2(deltaY, deltaX);
                            isAttacking = true;
                        }
                    }
                }
                break;

            case android.view.MotionEvent.ACTION_UP:
            case android.view.MotionEvent.ACTION_POINTER_UP:
                if (pointerID == joystickPointerID) {
                    joystickActive = false;
                    joystickPointerID = -1;
                    isMoving = false;
                    keyH.upPressed = false;
                    keyH.downPressed = false;
                    keyH.leftPressed = false;
                    keyH.rightPressed = false;
                    joystickHandleX = joystickBaseX;
                    joystickHandleY = joystickBaseY;
                }
                if (pointerID == attackJoystickPointerID) {
                    attackJoystickActive = false;
                    attackJoystickPointerID = -1;
                    if (isAttacking) {
                        player.attacking = true;
                        player.spriteCounter = 0;
                    }
                    isAttacking = false;
                    attackJoystickHandleX = attackJoystickBaseX;
                    attackJoystickHandleY = attackJoystickBaseY;
                }
                break;
        }
        return true;
    }


    public void pause() {
        gameThread = null;
    }

    public void resume() {
        startGameThread();
    }

    public void playMusic(int i) {
        music.loadMusic(i);
        music.loopMusic();
    }

    public void stopMusic() {
        music.stopMusic();
    }

    public void playAS(int i) {
        se.playSE(i);
    }
}