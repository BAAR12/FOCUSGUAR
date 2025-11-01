package com.example.focusguard;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.splashscreen.SplashScreen;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // Handle the system splash screen transition
        SplashScreen.Companion.installSplashScreen(this);

        super.onCreate(savedInstanceState);
        // Set the layout for your desired launch screen (from 1.png)
        setContentView(R.layout.activity_splash);

        // Wait for a few seconds on this screen, then launch the Login screen (MainActivity)
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
            @Override
            public void run() {
                // Start MainActivity (which is your login screen)
                Intent intent = new Intent(SplashActivity.this, MainActivity.class);
                startActivity(intent);
                // Finish this SplashActivity so the user can't go back to it
                finish();
            }
        }, 2000); // 2000 milliseconds = 2 second delay
    }
}
