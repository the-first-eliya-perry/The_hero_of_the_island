package com.example.theherooftheisland;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.example.theherooftheisland.main.GameView;

public class MainActivity extends AppCompatActivity {

    GameView gameView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Make app fullscreen
        getWindow().setFlags(
                android.view.WindowManager.LayoutParams.FLAG_FULLSCREEN,
                android.view.WindowManager.LayoutParams.FLAG_FULLSCREEN
        );

        // Hide the action bar
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        gameView = new GameView(this);
        setContentView(gameView);
        gameView.startGameThread();
    }
    //@Override
    //protected void onCreate(Bundle savedInstanceState) {
    //    super.onCreate(savedInstanceState);
    //    gameView = new GameView(this);
    //    setContentView(gameView);
    //   gameView.startGameThread();
    //}

    @Override
    protected void onPause() {
        super.onPause();
        gameView.pause();
    }

    @Override
    protected void onResume() {
        super.onResume();
        gameView.resume();
    }
}