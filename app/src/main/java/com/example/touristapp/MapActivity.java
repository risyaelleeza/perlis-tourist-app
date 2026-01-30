package com.example.touristapp;

import android.Manifest;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.firebase.auth.FirebaseAuth;

public class MapActivity extends AppCompatActivity {

    private WebView webView;
    private LocationManager locationManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_map);

        // 1. Initialize WebView
        webView = findViewById(R.id.map_webview);
        WebSettings webSettings = webView.getSettings();
        webSettings.setJavaScriptEnabled(true);
        webSettings.setDomStorageEnabled(true); // Required for Leaflet cache

        webView.setWebViewClient(new WebViewClient() {
            @Override
            public void onPageFinished(WebView view, String url) {
                // Wait for the HTML to be fully ready before pushing data
                webView.postDelayed(() -> {
                    loadDestinationMarkers();
                    requestLocationAndTrack();
                }, 1000);
            }
        });

        webView.loadUrl("file:///android_asset/map.html");

        // 2. Bottom Navigation Logic - Fixed ID to match XML
        BottomNavigationView bottomNav = findViewById(R.id.bottom_nav);
        if (bottomNav != null) {
            bottomNav.setSelectedItemId(R.id.nav_map);
            bottomNav.setOnItemSelectedListener(item -> {
                int id = item.getItemId();
                if (id == R.id.nav_explore) {
                    startActivity(new Intent(MapActivity.this, MainActivity.class));
                    finish();
                    return true;
                } else if (id == R.id.nav_saved) {
                    startActivity(new Intent(MapActivity.this, SavedActivity.class));
                    finish();
                    return true;
                } else if (id == R.id.nav_alerts) { // <--- FIXED: Added this block
                    startActivity(new Intent(MapActivity.this, AlertsActivity.class));
                    return true;
                } else if (id == R.id.nav_logout) {
                    FirebaseAuth.getInstance().signOut();
                    Intent intent = new Intent(MapActivity.this, LoginActivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                    finish();
                    return true;
                }
                return id == R.id.nav_map;
            });
        }
    }

    private void loadDestinationMarkers() {
        // Fetch all destinations from our static AppData list
        for (Destination d : AppData.getDestinations()) {
            // Clean the name to prevent JS errors with single quotes (e.g., Lake Como's)
            String safeName = d.getName().replace("'", "\\'");
            String script = "addMarker(" + d.getLatitude() + ", " + d.getLongitude() + ", '" + safeName + "');";
            webView.evaluateJavascript(script, null);
        }
    }

    private void requestLocationAndTrack() {
        locationManager = (LocationManager) getSystemService(Context.LOCATION_SERVICE);
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, 1);
            return;
        }

        try {
            locationManager.requestLocationUpdates(LocationManager.GPS_PROVIDER, 5000, 5, new LocationListener() {
                @Override
                public void onLocationChanged(@NonNull Location location) {
                    String script = "updateUserLocation(" + location.getLatitude() + "," + location.getLongitude() + ");";
                    webView.evaluateJavascript(script, null);
                }
                @Override public void onStatusChanged(String provider, int status, Bundle extras) {}
                @Override public void onProviderEnabled(@NonNull String provider) {}
                @Override public void onProviderDisabled(@NonNull String provider) {
                    Toast.makeText(MapActivity.this, "Please enable GPS", Toast.LENGTH_SHORT).show();
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}