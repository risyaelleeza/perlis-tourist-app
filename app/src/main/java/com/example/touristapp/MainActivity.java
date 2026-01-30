package com.example.touristapp;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.firebase.auth.FirebaseAuth;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView, rvCategories;
    private DestinationAdapter adapter;
    private List<Destination> destinationList;
    private EditText etSearch;
    private ImageView ivClearSearch;
    private TextView tvResultsCount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Initialize UI Elements
        etSearch = findViewById(R.id.et_search);
        ivClearSearch = findViewById(R.id.iv_clear_search);
        tvResultsCount = findViewById(R.id.tv_results_count);
        recyclerView = findViewById(R.id.recycler_destinations);
        rvCategories = findViewById(R.id.rv_categories);

        // 2. Load Data and Setup Adapter
        destinationList = AppData.getDestinations();
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new DestinationAdapter(this, destinationList);
        recyclerView.setAdapter(adapter);

        updateResultsCount(destinationList.size());

        // 3. Real-time Search Logic (Multi-field: Name, Location, Category)
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                // Toggle "X" button visibility
                ivClearSearch.setVisibility(s.length() > 0 ? View.VISIBLE : View.GONE);
                // Filter the list as user types
                filterBySearch(s.toString());
            }
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void afterTextChanged(Editable s) {}
        });

        // Handle Keyboard Search Button
        etSearch.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                hideKeyboard();
                return true;
            }
            return false;
        });

        ivClearSearch.setOnClickListener(v -> etSearch.setText(""));

        // 4. Category Filtering Logic
        List<Category> categories = AppData.getCategories();
        CategoryAdapter categoryAdapter = new CategoryAdapter(categories, category -> {
            if (category.getName().equals("All")) {
                adapter.updateList(destinationList);
                updateResultsCount(destinationList.size());
            } else {
                filterByCategory(category.getName());
            }
        });
        rvCategories.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        rvCategories.setAdapter(categoryAdapter);

        if (rvCategories.getItemAnimator() instanceof androidx.recyclerview.widget.SimpleItemAnimator) {
            ((androidx.recyclerview.widget.SimpleItemAnimator) rvCategories.getItemAnimator())
                    .setSupportsChangeAnimations(false);
        }

        // 5. Bottom Navigation Setup
        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);
        bottomNav.setSelectedItemId(R.id.nav_explore);
        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();

            if (id == R.id.nav_logout) {
                FirebaseAuth.getInstance().signOut();
                Intent intent = new Intent(MainActivity.this, LoginActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
                return true;
            } else if (id == R.id.nav_map) {
                startActivity(new Intent(MainActivity.this, MapActivity.class));
                return true;
            } else if (id == R.id.nav_saved) {
                startActivity(new Intent(MainActivity.this, SavedActivity.class));
                return true;
            } else if (id == R.id.nav_alerts) { // <--- FIXED: Added this block
                startActivity(new Intent(MainActivity.this, AlertsActivity.class));
                return true;
            }
            return id == R.id.nav_explore;
        });
    }

    private void filterBySearch(String query) {
        List<Destination> filteredList = new ArrayList<>();
        String lowerQuery = query.toLowerCase().trim();

        for (Destination d : destinationList) {
            // Broad search logic: Check Name, Location, and Category
            boolean matchesName = d.getName().toLowerCase().contains(lowerQuery);
            boolean matchesLocation = d.getLocation().toLowerCase().contains(lowerQuery);
            boolean matchesCategory = d.getCategory().toLowerCase().contains(lowerQuery);

            if (matchesName || matchesLocation || matchesCategory) {
                filteredList.add(d);
            }
        }
        adapter.updateList(filteredList);
        updateResultsCount(filteredList.size());
    }

    private void filterByCategory(String categoryName) {
        List<Destination> filteredList = new ArrayList<>();
        for (Destination d : destinationList) {
            if (d.getCategory().equalsIgnoreCase(categoryName)) {
                filteredList.add(d);
            }
        }
        adapter.updateList(filteredList);
        updateResultsCount(filteredList.size());
    }

    private void updateResultsCount(int count) {
        tvResultsCount.setText(count + " destinations found");
    }

    private void hideKeyboard() {
        View view = this.getCurrentFocus();
        if (view != null) {
            InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
            imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }
}