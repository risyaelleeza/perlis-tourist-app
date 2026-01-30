package com.example.touristapp;

import android.os.Bundle;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;

public class AboutActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about);

        // 1. Setup Action Bar with title and back button
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("About Developers");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true); // Shows the back arrow
        }
    }

    // 2. Handle the back button click event
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish(); // Closes this activity and returns to previous screen
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}