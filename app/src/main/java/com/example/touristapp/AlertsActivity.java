package com.example.touristapp;

import android.content.Intent;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.auth.FirebaseAuth;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class AlertsActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private AlertAdapter adapter;
    private List<Alert> alertList;
    private DatabaseReference alertsRef, weatherRef;
    private ProgressBar progressBar;
    private TextView tvWeatherTemp, tvWeatherCond, tvLastUpdated;
    private ImageView ivWeatherIcon;
    private LinearLayout weatherBg;
    private Spinner locationSpinner;
    private String currentSelectedCity = "kangar";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_alerts);

        // UI Init
        recyclerView = findViewById(R.id.recycler_alerts);
        progressBar = findViewById(R.id.progress_bar);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        tvWeatherTemp = findViewById(R.id.tv_alert_weather_temp);
        tvWeatherCond = findViewById(R.id.tv_alert_weather_cond);
        tvLastUpdated = findViewById(R.id.tv_last_updated);
        ivWeatherIcon = findViewById(R.id.iv_weather_icon);
        weatherBg = findViewById(R.id.layout_weather_bg);
        locationSpinner = findViewById(R.id.spinner_weather_location);

        alertList = new ArrayList<>();
        adapter = new AlertAdapter(this, alertList);
        recyclerView.setAdapter(adapter);

        // Firebase Setup
        String dbUrl = "https://tourist-app-15077-default-rtdb.asia-southeast1.firebasedatabase.app";
        FirebaseDatabase db = FirebaseDatabase.getInstance(dbUrl);
        alertsRef = db.getReference("alerts");
        // Path fix for double folder
        weatherRef = db.getReference("weather").child("weather");

        // Spinner Logic
        String[] cities = {"kangar", "arau", "kaki_bukit", "perlis_state_park", "padang_besar", "beseri", "wang_kelian", "sg_batu_pahat", "border"};
        ArrayAdapter<String> cityAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, cities);
        cityAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        locationSpinner.setAdapter(cityAdapter);

        locationSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                currentSelectedCity = cities[position];
                loadWeatherData();
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        loadAlerts();
        setupBottomNav();
    }

    private void loadAlerts() {
        alertsRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                alertList.clear();
                boolean shouldVibrate = false;
                for (DataSnapshot data : snapshot.getChildren()) {
                    Alert alert = data.getValue(Alert.class);
                    if (alert != null) {
                        alertList.add(alert);
                        // Standardized to getLevel()
                        if ("HIGH".equalsIgnoreCase(alert.getLevel())) shouldVibrate = true;
                    }
                }
                if (shouldVibrate) triggerVibration();
                adapter.notifyDataSetChanged();
                progressBar.setVisibility(View.GONE);
            }
            @Override
            public void onCancelled(@NonNull DatabaseError error) {}
        });
    }

    private void loadWeatherData() {
        weatherRef.child(currentSelectedCity).addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()) {
                    String temp = snapshot.child("temp").getValue(String.class);
                    String cond = snapshot.child("condition").getValue(String.class);
                    tvWeatherTemp.setText(temp);
                    tvWeatherCond.setText(cond);
                    tvLastUpdated.setText("Updated at " + new SimpleDateFormat("HH:mm", Locale.getDefault()).format(new Date()));
                    updateUIColors(cond);
                }
            }
            @Override
            public void onCancelled(@NonNull DatabaseError error) {}
        });
    }

    private void updateUIColors(String cond) {
        if (cond == null) return;
        String c = cond.toLowerCase();
        if (c.contains("sunny")) {
            weatherBg.setBackgroundColor(Color.parseColor("#FF9800"));
            ivWeatherIcon.setImageResource(R.drawable.ic_sunny);
        } else if (c.contains("rain")) {
            weatherBg.setBackgroundColor(Color.parseColor("#1976D2"));
            ivWeatherIcon.setImageResource(R.drawable.ic_rainy);
        } else {
            weatherBg.setBackgroundColor(Color.parseColor("#607D8B"));
            ivWeatherIcon.setImageResource(R.drawable.ic_cloudy);
        }
    }

    private void triggerVibration() {
        Vibrator v = (Vibrator) getSystemService(VIBRATOR_SERVICE);
        if (v != null && v.hasVibrator()) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                v.vibrate(VibrationEffect.createOneShot(500, VibrationEffect.DEFAULT_AMPLITUDE));
            } else { v.vibrate(500); }
        }
    }

    private void setupBottomNav() {
        BottomNavigationView bottomNav = findViewById(R.id.bottom_nav);

        bottomNav.setSelectedItemId(R.id.nav_alerts);

        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();

            if (id == R.id.nav_explore) {
                // Goes to the Explore page
                Intent intent = new Intent(AlertsActivity.this, MainActivity.class);
                startActivity(intent);
                overridePendingTransition(0, 0); // Removes the flickering effect
                finish(); // Closes AlertsActivity
                return true;
            } else if (id == R.id.nav_saved) {
                // Goes to the Saved Destinations page
                Intent intent = new Intent(AlertsActivity.this, SavedActivity.class);
                startActivity(intent);
                overridePendingTransition(0, 0);
                finish();
                return true;
            } else if (id == R.id.nav_alerts) {

                return true;
            } else if (id == R.id.nav_logout) {
                FirebaseAuth.getInstance().signOut();
                startActivity(new Intent(AlertsActivity.this, LoginActivity.class));
                finishAffinity();
                return true;
            } else if (id == R.id.nav_map) {
                startActivity(new Intent(AlertsActivity.this, MapActivity.class));
                return true;
            }
            return false;
        });
    }
}

