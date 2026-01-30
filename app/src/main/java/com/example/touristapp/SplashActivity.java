package com.example.touristapp;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.auth.FirebaseAuth;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        new Handler().postDelayed(() -> {
            // Check if user is already signed in
            if (FirebaseAuth.getInstance().getCurrentUser() != null) {
                // User is logged in, skip Login and go to Main
                startActivity(new Intent(SplashActivity.this, MainActivity.class));
            } else {
                // No user found, send to Login page
                startActivity(new Intent(SplashActivity.this, LoginActivity.class));
            }
            finish(); // Close SplashActivity so user can't go back to it
        }, 3000); // 3000ms = 3 seconds
    }
}