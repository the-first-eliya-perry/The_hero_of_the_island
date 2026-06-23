package com.example.theherooftheisland.main;

import android.graphics.Bitmap;

public class UtilityTool {

    public Bitmap scaleImage(Bitmap original, int width, int height) {
        return Bitmap.createScaledBitmap(original, width, height, true);
    }

}