package com.example.flighttracker;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity {

    private DrawerLayout drawerLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        drawerLayout = findViewById(R.id.drawer_layout);
        
        // Setup Search Bar Menu Icon to open Drawer
        ImageView menuIcon = findViewById(R.id.menu_icon);
        if (menuIcon != null) {
            menuIcon.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    drawerLayout.openDrawer(GravityCompat.START);
                }
            });
        }

        // Setup Floating Action Button
        FloatingActionButton fab = findViewById(R.id.fab_my_location);
        if (fab != null) {
            fab.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Toast.makeText(MainActivity.this, "My Location Clicked", Toast.LENGTH_SHORT).show();
                }
            });
        }

        // Setup Bottom Sheet Behavior
        View bottomSheet = findViewById(R.id.bottom_sheet);
        if (bottomSheet != null) {
            BottomSheetBehavior<View> behavior = BottomSheetBehavior.from(bottomSheet);
            behavior.setState(BottomSheetBehavior.STATE_COLLAPSED);
        }
        
        // Setup Navigation View
        NavigationView navigationView = findViewById(R.id.nav_view);
        if (navigationView != null) {
            navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
                @Override
                public boolean onNavigationItemSelected(android.view.MenuItem item) {
                    drawerLayout.closeDrawer(GravityCompat.START);
                    if (item.getItemId() == R.id.nav_settings) {
                        android.content.Intent intent = new android.content.Intent(MainActivity.this, SettingsActivity.class);
                        startActivity(intent);
                    } else {
                        Toast.makeText(MainActivity.this, item.getTitle() + " selected", Toast.LENGTH_SHORT).show();
                    }
                    return true;
                }
            });
        }

        // View Toggle Logic
        final View flightListContainer = findViewById(R.id.flight_list_container);
        final View flightDetailContainer = findViewById(R.id.flight_detail_container);

        View.OnClickListener rowClickListener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (flightListContainer != null && flightDetailContainer != null) {
                    flightListContainer.setVisibility(View.GONE);
                    flightDetailContainer.setVisibility(View.VISIBLE);
                }
            }
        };

        View row1 = findViewById(R.id.flight_row_1);
        View row2 = findViewById(R.id.flight_row_2);
        View row3 = findViewById(R.id.flight_row_3);
        View row4 = findViewById(R.id.flight_row_4);
        View row5 = findViewById(R.id.flight_row_5);

        if (row1 != null) row1.setOnClickListener(rowClickListener);
        if (row2 != null) row2.setOnClickListener(rowClickListener);
        if (row3 != null) row3.setOnClickListener(rowClickListener);
        if (row4 != null) row4.setOnClickListener(rowClickListener);
        if (row5 != null) row5.setOnClickListener(rowClickListener);

        // Setup Flight Card Click Listener to open Activity
        View flightCard = findViewById(R.id.flight_card_include);
        if (flightCard != null) {
            flightCard.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    android.content.Intent intent = new android.content.Intent(MainActivity.this, FlightDetailsActivity.class);
                    startActivity(intent);
                }
            });
        }
    }

    @Override
    public void onBackPressed() {
        if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
            drawerLayout.closeDrawer(GravityCompat.START);
        } else {
            View flightListContainer = findViewById(R.id.flight_list_container);
            View flightDetailContainer = findViewById(R.id.flight_detail_container);
            if (flightDetailContainer != null && flightDetailContainer.getVisibility() == View.VISIBLE) {
                flightDetailContainer.setVisibility(View.GONE);
                if (flightListContainer != null) {
                    flightListContainer.setVisibility(View.VISIBLE);
                }
            } else {
                super.onBackPressed();
            }
        }
    }
}
