package com.example.theherooftheisland.main;

public class KeyHandler {

    GameView gp;
    public boolean upPressed, downPressed, leftPressed, rightPressed, CtrlPressed, E_Pressed, R_Pressed;
    boolean CheckdrawTime = false;

    public KeyHandler(GameView gp) {
        this.gp = gp;
    }

    public void titleState(String button) {
        if (gp.ui.titleScreenState == 0) {
            if (gp.ui.comandNum == 0) {
            if (button.equals("down")) {
                gp.ui.comandNum++;
            } else if (button.equals("enter")) {
                gp.player.nomad = true;
                gp.player.canSwim = false;
                gp.GameState = gp.WaitState;
                gp.rades.in_wait = true;
                gp.playMusic(0);
            }
        } if (gp.ui.comandNum == 1) {
                if (button.equals("down")) {
                    gp.ui.comandNum++;
                } else if (button.equals("up")) {
                    gp.ui.comandNum--;
                } else if (button.equals("enter")) {
                }
            } else if (gp.ui.comandNum == 2) {
                if (button.equals("up")) {
                    gp.ui.comandNum--;
                } else if (button.equals("enter")) {
                    // exit app
                }
            }
        } else if (gp.ui.titleScreenState == 1) {
            if (gp.ui.comandNum == 0) {
                if (button.equals("down")) {
                    gp.ui.comandNum++;
                } else if (button.equals("enter")) {
                    gp.player.nomad = true;
                    gp.player.canSwim = false;
                    gp.GameState = gp.WaitState;
                    gp.playMusic(0);
                }
            }
        }
    }

    public void dialogueState(String button) {
        if (button.equals("enter")) {
            if (gp.player.Event == true) {
                gp.GameState = gp.PlayState;
                gp.player.Event = false;
            } else {
                gp.npc[0].dialogueindex++;
                if (gp.npc[0].Dialogues[gp.npc[0].dialogueindex] == null) {
                    gp.ui.currentDialogue = gp.npc[0].noMoreDialogue[0];
                    gp.npc[0].dialogueindex = 0;
                    // Open shop instead of returning to play
                    gp.GameState = gp.ShopState;
                } else {
                    gp.npc[0].speak();
                }
            }
        }
        if (button.equals("E")) {
            gp.GameState = gp.PlayState;
            gp.npc[0].dialogueindex = 0;
            gp.EndingDialogue = true;
            gp.player.Event = false;
        }
    }

    public void characterState(String button) {

    }

    public void pauseState(String button) {
        if (button.equals("pause")) {
            gp.GameState = gp.PlayState;
        }
    }



    public void onButtonPressed(String button) {
        if (gp.GameState == gp.titleState) {
            titleState(button);
        } else if (gp.GameState == gp.PlayState) {
            if (button.equals("up")) upPressed = true;
            if (button.equals("down")) downPressed = true;
            if (button.equals("left")) leftPressed = true;
            if (button.equals("right")) rightPressed = true;
            if (button.equals("attack")) gp.player.attacking = true;
            if (button.equals("E")) E_Pressed = true;
            if (button.equals("sprint")) CtrlPressed = true;
            if (button.equals("pause")) gp.GameState = gp.PauseState;
            if (button.equals("R")) {
                if (R_Pressed == false) {
                    R_Pressed = true;
                    gp.player.pereper_attacking = true;
                } else {
                    R_Pressed = false;
                    gp.player.pereper_attacking = false;
                }
            }
            if (gp.player.life <= 0) {
                gp.GameState = gp.DeathState;
            }
        } else if (gp.GameState == gp.PauseState) {
            pauseState(button);
        } else if (gp.GameState == gp.DialogueState) {
            dialogueState(button);
        } else if (gp.GameState == gp.CharacterState) {
            characterState(button);
        }
    }

    public void onButtonReleased(String button) {
        if (button.equals("up")) upPressed = false;
        if (button.equals("down")) downPressed = false;
        if (button.equals("left")) leftPressed = false;
        if (button.equals("right")) rightPressed = false;
        if (button.equals("sprint")) CtrlPressed = false;
        if (button.equals("E")) E_Pressed = false;
    }
}