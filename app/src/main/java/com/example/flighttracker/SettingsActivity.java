package com.example.flighttracker;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.preference.PreferenceFragmentCompat;

public class SettingsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Creating layout programmatically since it's just a toolbar + fragment container
        android.widget.LinearLayout root = new android.widget.LinearLayout(this);
        root.setOrientation(android.widget.LinearLayout.VERTICAL);
        root.setLayoutParams(new android.view.ViewGroup.LayoutParams(
                android.view.ViewGroup.LayoutParams.MATCH_PARENT, 
                android.view.ViewGroup.LayoutParams.MATCH_PARENT));
        
        Toolbar toolbar = new Toolbar(this);
        toolbar.setTitle("Settings");
        toolbar.setTitleTextColor(android.graphics.Color.WHITE);
        toolbar.setBackgroundColor(android.graphics.Color.parseColor("#4285F4")); // Blue header
        root.addView(toolbar, new android.widget.LinearLayout.LayoutParams(
                android.view.ViewGroup.LayoutParams.MATCH_PARENT, 
                (int)(56 * getResources().getDisplayMetrics().density)));
        
        android.widget.FrameLayout container = new android.widget.FrameLayout(this);
        container.setId(android.view.View.generateViewId());
        root.addView(container, new android.widget.LinearLayout.LayoutParams(
                android.view.ViewGroup.LayoutParams.MATCH_PARENT, 
                android.view.ViewGroup.LayoutParams.MATCH_PARENT));
        
        setContentView(root);
        
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            toolbar.getNavigationIcon().setTint(android.graphics.Color.WHITE);
        }

        getSupportFragmentManager()
                .beginTransaction()
                .replace(container.getId(), new SettingsFragment())
                .commit();
    }
    
    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }

    public static class SettingsFragment extends PreferenceFragmentCompat {
        @Override
        public void onCreatePreferences(Bundle savedInstanceState, String rootKey) {
            setPreferencesFromResource(R.xml.preferences, rootKey);
        }
    }
}
