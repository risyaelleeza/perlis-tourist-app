package com.example.touristapp;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // 1. Get Data from Intent
        Destination destination = (Destination) getIntent().getSerializableExtra("destination_data");

        // 2. Null check
        if (destination == null) {
            Toast.makeText(this, "Error: Destination data not found", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // 3. Initialize UI
        TextView tvTitle = findViewById(R.id.tv_detail_title);
        TextView tvLocation = findViewById(R.id.tv_location);
        TextView tvAbout = findViewById(R.id.tv_detail_about);
        ImageView ivImage = findViewById(R.id.img_detail);
        TextView tvRulesInfo = findViewById(R.id.tv_rules_info);
        TextView tvRoad = findViewById(R.id.tv_road_status);
        TextView tvFacilities = findViewById(R.id.tv_facility_status);
        TextView tvNetwork = findViewById(R.id.tv_network_status);
        TextView tvOpeningHours = findViewById(R.id.tv_opening_hours);
        TextView tvContact = findViewById(R.id.tv_contact);
        TextView tvCoordinates = findViewById(R.id.tv_coordinates);
        TextView tvAttract1 = findViewById(R.id.tv_attract1);
        TextView tvAttract2 = findViewById(R.id.tv_attract2);
        TextView tvAttract3 = findViewById(R.id.tv_attract3);
        TextView tvAttract4 = findViewById(R.id.tv_attract4);
        TextView tvTicket = findViewById(R.id.tv_ticket);
        Button btnDirections = findViewById(R.id.btn_start_navigation);

        // 4. Set Data
        tvTitle.setText(destination.getName());
        tvLocation.setText("📍: " + destination.getLocation());
        tvAbout.setText(destination.getAbout());
        tvOpeningHours.setText("🕒: " + destination.getOpeningHours());
        tvContact.setText("📞: " + destination.getContact());
        tvCoordinates.setText("📍: " + destination.getLatitude() + "° N, " + destination.getLongitude() + "° E");
        tvAttract1.setText("• " + destination.getAttract1());
        tvAttract2.setText("• " + destination.getAttract2());
        tvAttract3.setText("• " + destination.getAttract3());
        tvAttract4.setText("• " + destination.getAttract4());
        tvTicket.setText(destination.getTicket());

        // Load image dynamically
        int resId = getResources().getIdentifier(destination.getImageName(), "drawable", getPackageName());
        ivImage.setImageResource(resId != 0 ? resId : destination.getImageResId());

        // Rules / Safety info
        String info = "• Bring: " + destination.getBring() +
                "\n• Rules & Tips: " + destination.getRules() +
                "\n• Shops available: " + destination.getBuy();
        tvRulesInfo.setText(info);

        // Infrastructure status
        tvRoad.setText("Road Conditions: " + destination.getRoadStatus());
        tvFacilities.setText("Facilities: " + destination.getFacilityStatus());
        tvNetwork.setText("Network Connectivity: " + destination.getNetworkStatus());

        // 5. Navigation Button
        btnDirections.setOnClickListener(v -> {
            try {
                Uri gmmIntentUri = Uri.parse("google.navigation:q="
                        + destination.getLatitude() + ","
                        + destination.getLongitude());
                Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);
                mapIntent.setPackage("com.google.android.apps.maps");
                startActivity(mapIntent);
            } catch (Exception e) {
                Toast.makeText(this, "Google Maps not installed", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
