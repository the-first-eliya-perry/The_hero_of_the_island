package com.example.theherooftheisland.main;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.MediaPlayer;
import android.media.SoundPool;

public class Sound {

    Context context;
    MediaPlayer mediaPlayer;
    SoundPool soundPool;
    int soundIDs[] = new int[30];

    String musicFiles[] = {
            "sound/BlueBoyAdventure.wav",
            "sound/coin.wav",
            "sound/powerup.wav",
            "sound/unlock.wav",
            "sound/fanfare.wav"
    };

    public Sound(Context context) {
        this.context = context;
        soundPool = new SoundPool.Builder()
                .setMaxStreams(6)
                .build();
    }

    public void loadMusic(int i) {
        try {
            if (mediaPlayer != null) {
                mediaPlayer.release();
                mediaPlayer = null;
            }
            AssetFileDescriptor afd = context.getAssets().openFd(musicFiles[i]);
            mediaPlayer = new MediaPlayer();
            mediaPlayer.setDataSource(
                    afd.getFileDescriptor(),
                    afd.getStartOffset(),
                    afd.getLength()
            );
            mediaPlayer.prepare();
            afd.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void loadSE(int index) {
        try {
            AssetFileDescriptor afd = context.getAssets().openFd(musicFiles[index]);
            soundIDs[index] = soundPool.load(afd, 1);
            afd.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void playMusic() {
        if (mediaPlayer != null) {
            mediaPlayer.start();
        }
    }

    public void loopMusic() {
        if (mediaPlayer != null) {
            mediaPlayer.setLooping(true);
            mediaPlayer.start();
        }
    }

    public void stopMusic() {
        if (mediaPlayer != null) {
            try {
                mediaPlayer.stop();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void playSE(int index) {
        soundPool.play(soundIDs[index], 1, 1, 0, 0, 1);
    }
}