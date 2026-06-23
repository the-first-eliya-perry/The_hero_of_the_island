package com.example.theherooftheisland.main;
import com.example.theherooftheisland.main.GameView;

public class RadesSystem {

    GameView gp;
    public int radeNum = 1;
    public int monster_num = 0;
    public boolean in_wait;
    public RadesSystem(GameView gp) {
        this.gp = gp;
    }

    public void startRade(int radeNum){
        for(int i = 0; i < radeNum; i++){
            gp.aSetter.setMonster();
        }
    }

    public boolean radeOver(){
        for(int i = 0; i < gp.monster.length; i++){
            if(gp.monster[i] != null){
                return false;
            }
        }
        return true;
    }


}

