package com.example.theherooftheisland.main;

import com.example.theherooftheisland.entity.NPC_OldMan;
import com.example.theherooftheisland.monster.MON_GreenSlime;
import com.example.theherooftheisland.object.OBJ_Boots;
import com.example.theherooftheisland.object.OBJ_Door;
import com.example.theherooftheisland.object.OBJ_Key;
import com.example.theherooftheisland.object.OBJ_Spear;
import com.example.theherooftheisland.object.OBJ_Sword;

public class AssetSetter {

    GameView gp;
    private int timeing = 0;

    public AssetSetter(GameView gp) {
        this.gp = gp;
    }

    public void setObject() {
        gp.obj[0] = new OBJ_Key(gp);
        gp.obj[0].worldX = 24 * gp.tileSize;
        gp.obj[0].worldY = 24 * gp.tileSize;

        gp.obj[1] = new OBJ_Door(gp);
        gp.obj[1].worldX = 10 * gp.tileSize;
        gp.obj[1].worldY = 12 * gp.tileSize;

        gp.obj[4] = new OBJ_Boots(gp);
        gp.obj[4].worldX = 23 * gp.tileSize;
        gp.obj[4].worldY = 23 * gp.tileSize;

        gp.obj[6] = new OBJ_Spear(gp);
        gp.obj[7] = new OBJ_Sword(gp);
    }

    public void setNPC() {
        //gp.npc[0] = new NPC_OldMan(gp);
        //gp.npc[0].worldX = gp.tileSize * 48;
        //gp.npc[0].worldY = gp.tileSize * 2;

        //gp.npc[1] = new NPC_OldMan(gp);
        //gp.npc[1].worldX = gp.tileSize * 46;
        //gp.npc[1].worldY = gp.tileSize * 3;
    }

    public void setMonster() {
        //    gp.monster[0] = new MON_GreenSlime(gp);
        //    gp.monster[0].worldX = gp.tileSize * 23;
        //    gp.monster[0].worldY = gp.tileSize * 33;

        //    gp.monster[1] = new MON_GreenSlime(gp);
        //    gp.monster[1].worldX = gp.tileSize * 23;
        //    gp.monster[1].worldY = gp.tileSize * 36;

        //    for (int i = 0; i < gp.monster.length; i++) {
        //        gp.deaths[i] = 0;
        //    }
        gp.monster[gp.rades.monster_num] = new MON_GreenSlime(gp);
        gp.monster[gp.rades.monster_num].worldX = gp.tileSize * 20;
        gp.monster[gp.rades.monster_num].worldY = gp.tileSize * 20;

        gp.monster[gp.rades.monster_num+1] = new MON_GreenSlime(gp);
        gp.monster[gp.rades.monster_num+1].worldX = gp.tileSize * 20;
        gp.monster[gp.rades.monster_num+1].worldY = gp.tileSize * 27;

        gp.monster[gp.rades.monster_num+2] = new MON_GreenSlime(gp);
        gp.monster[gp.rades.monster_num+2].worldX = gp.tileSize * 22;
        gp.monster[gp.rades.monster_num+2].worldY = gp.tileSize * 30;

        gp.monster[gp.rades.monster_num+3] = new MON_GreenSlime(gp);
        gp.monster[gp.rades.monster_num+3].worldX = gp.tileSize * 28;
        gp.monster[gp.rades.monster_num+3].worldY = gp.tileSize * 30;

        gp.monster[gp.rades.monster_num+4] = new MON_GreenSlime(gp);
        gp.monster[gp.rades.monster_num+4].worldX = gp.tileSize * 30;
        gp.monster[gp.rades.monster_num+4].worldY = gp.tileSize * 30;

        gp.monster[gp.rades.monster_num+5] = new MON_GreenSlime(gp);
        gp.monster[gp.rades.monster_num+5].worldX = gp.tileSize * 30;
        gp.monster[gp.rades.monster_num+5].worldY = gp.tileSize * 22;

        gp.monster[gp.rades.monster_num+6] = new MON_GreenSlime(gp);
        gp.monster[gp.rades.monster_num+6].worldX = gp.tileSize * 28;
        gp.monster[gp.rades.monster_num+6].worldY = gp.tileSize * 20;

        gp.monster[gp.rades.monster_num+7] = new MON_GreenSlime(gp);
        gp.monster[gp.rades.monster_num+7].worldX = gp.tileSize * 22;
        gp.monster[gp.rades.monster_num+7].worldY = gp.tileSize * 20;
    }

    public void update() {
        timeing++;
        if (timeing >= 600) {
            for (int i = 0; i < gp.monster.length; i++) {
                if (gp.monster[i] == null) {
                    boolean placeIsBlocked = false;
                    for (int j = 0; j < gp.entityList.size(); j++) {
                        if (gp.entityList.get(j).worldX == gp.tileSize * 23 &&
                                gp.entityList.get(j).worldX == gp.tileSize * 33) {
                            placeIsBlocked = true;
                            break;
                        }
                    }
                    if (!placeIsBlocked) {
                        gp.monster[i] = new MON_GreenSlime(gp);
                        gp.monster[i].worldX = gp.tileSize * 23;
                        gp.monster[i].worldY = gp.tileSize * 33;
                    }
                    break;
                }
            }
            timeing = 0;
        }
    }
}