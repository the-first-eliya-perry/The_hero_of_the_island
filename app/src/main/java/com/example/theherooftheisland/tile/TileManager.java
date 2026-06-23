package com.example.theherooftheisland.tile;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

import com.example.theherooftheisland.main.GameView;
import com.example.theherooftheisland.main.UtilityTool;

public class TileManager {

    GameView gp;
    public Tile[] tile;
    public int mapTileNum[][];
    public TileManager(GameView gp) {
        this.gp = gp;
        tile = new Tile[70];
        mapTileNum = new int[gp.maxWorldCol][gp.maxWorldRow];
        getTileImage();
        loadMap("maps/ranks.txt");
    }

    public void getTileImage() {
        setup(0, "grass00", false, false);
        setup(1, "grass00", false, false);
        setup(2, "grass00", false, false);
        setup(3, "grass00", false, false);
        setup(4, "grass00", false, false);
        setup(5, "grass00", false, false);
        setup(6, "grass00", false, false);
        setup(7, "grass00", false, false);
        setup(8, "grass00", false, false);
        setup(9, "grass00", false, false);
        setup(10, "grass00", false, false);
        setup(11, "grass01", false, false);
        setup(12, "water00", false, true);
        setup(13, "water01", false, true);
        setup(14, "water02", false, true);
        setup(15, "water03", false, true);
        setup(16, "water04", false, true);
        setup(17, "water05", false, true);
        setup(18, "water06", false, true);
        setup(19, "water07", false, true);
        setup(20, "water08", false, true);
        setup(21, "water09", false, true);
        setup(22, "water10", false, true);
        setup(23, "water11", false, true);
        setup(24, "water12", false, true);
        setup(25, "water13", false, true);
        setup(26, "road00", false, false);
        setup(27, "road01", false, false);
        setup(28, "road02", false, false);
        setup(29, "road03", false, false);
        setup(30, "road04", false, false);
        setup(31, "road05", false, false);
        setup(32, "road06", false, false);
        setup(33, "road07", false, false);
        setup(34, "road08", false, false);
        setup(35, "road09", false, false);
        setup(36, "road10", false, false);
        setup(37, "road11", false, false);
        setup(38, "road12", false, false);
        setup(39, "earth", false, false);
        setup(40, "wall", true, false);
        setup(41, "tree", true, false);
        setup(42, "water12", true, true);
        setup(43, "water00", false, true);
        setup(44, "water03", true, false);
        setup(45, "water05", true, false);
        setup(46, "water06", true, false);
        setup(47, "water08", true, false);
        setup(48, "water02", true, false);
        setup(49, "water04", true, false);
        setup(50, "water07", true, false);
        setup(51, "water09", true, false);
        setup(52, "house_left_side", true, false);
        setup(53, "house_right_side", true, false);
        setup(54, "house_middle", true, false);
        setup(55, "house_middle_roof", true, false);
        setup(56, "house_right_roof", true, false);
        setup(57, "house_left_roof", true, false);
        setup(58, "hut",true,false);
        setup(59, "floor01",false,false);
        setup(60, "table01",true,false);
        setup(61, "bed",true,false);
    }

    public void setup(int index, String imageName, boolean collision, boolean swim) {
        UtilityTool uTool = new UtilityTool();
        try {
            tile[index] = new Tile();
            InputStream is = gp.getContext().getAssets().open("tiles/" + imageName + ".png");
            Bitmap image = BitmapFactory.decodeStream(is);
            tile[index].image = uTool.scaleImage(image, gp.tileSize, gp.tileSize);
            tile[index].collision = collision;
            tile[index].swim = swim;
            is.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void loadMap(String filePath) {
        try {
            InputStream is = gp.getContext().getAssets().open(filePath);
            BufferedReader br = new BufferedReader(new InputStreamReader(is));
            int col = 0;
            int row = 0;
            while (col < gp.maxWorldCol && row < gp.maxWorldRow) {
                String line = br.readLine();
                while (col < gp.maxWorldCol) {
                    String number[] = line.split(" ");
                    int num = Integer.parseInt(number[col]);
                    mapTileNum[col][row] = num;
                    col++;
                }
                if (col == gp.maxWorldCol) {
                    col = 0;
                    row++;
                }
            }
            br.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void draw(Canvas canvas, Paint paint) {
        int WorldCol = 0;
        int WorldRow = 0;

        // Snapshot these so a mid-reset frame can't cause out-of-bounds
        int cols = gp.maxWorldCol;
        int rows = gp.maxWorldRow;

        while (WorldCol < cols && WorldRow < rows) {
            // Guard against array size mismatch during reset
            if (WorldCol >= mapTileNum.length || WorldRow >= mapTileNum[0].length) break;

            int tileNum = mapTileNum[WorldCol][WorldRow];
            int worldX = WorldCol * gp.tileSize;
            int worldY = WorldRow * gp.tileSize;
            int screenX = (int) (worldX - gp.unSeen.worldX + gp.unSeen.screenX);
            int screenY = (int) (worldY - gp.unSeen.worldY + gp.unSeen.screenY);

            if (worldX + gp.tileSize > gp.unSeen.worldX - gp.unSeen.screenX &&
                    worldX - gp.tileSize < gp.unSeen.worldX + gp.unSeen.screenX &&
                    worldY + gp.tileSize > gp.unSeen.worldY - gp.unSeen.screenY &&
                    worldY - gp.tileSize < gp.unSeen.worldY + gp.unSeen.screenY) {
                if (tileNum >= 0 && tileNum < tile.length && tile[tileNum] != null && tile[tileNum].image != null) {
                    canvas.drawBitmap(tile[tileNum].image, screenX, screenY, paint);
                }
            }

            WorldCol++;
            if (WorldCol == cols) {
                WorldCol = 0;
                WorldRow++;
            }
        }
    }
}