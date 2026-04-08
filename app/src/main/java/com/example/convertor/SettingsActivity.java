package com.example.convertor;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class SettingsActivity extends AppCompatActivity {

    private TextView themeTextView;
    private Button toggleThemeButton;
    private boolean isDarkMode;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        themeTextView = findViewById(R.id.themeTextView);
        toggleThemeButton = findViewById(R.id.toggleThemeButton);

        // 1. Read the current preference (Exact concept from your App16)
        SharedPreferences sP = getSharedPreferences("ThemePref", MODE_PRIVATE);
        
        // We use boolean here because dark mode is a True/False state
        isDarkMode = sP.getBoolean("isDark", false);

        if (isDarkMode) {
            themeTextView.setText("Current Theme: Dark");
        } else {
            themeTextView.setText("Current Theme: Light");
        }

        // 2. Set Click Listener to Toggle
        toggleThemeButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Toggle the boolean state (if true make false, if false make true)
                isDarkMode = !isDarkMode;

                // Save the new value into SharedPreferences (Exact concept from App16)
                SharedPreferences sP = getSharedPreferences("ThemePref", MODE_PRIVATE);
                SharedPreferences.Editor ed = sP.edit();
                ed.putBoolean("isDark", isDarkMode);
                ed.apply();

                // Apply the theme immediately
                if (isDarkMode) {
                    AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
                    themeTextView.setText("Current Theme: Dark");
                    Toast.makeText(SettingsActivity.this, "Dark Mode Enabled", Toast.LENGTH_SHORT).show();
                } else {
                    AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
                    themeTextView.setText("Current Theme: Light");
                    Toast.makeText(SettingsActivity.this, "Light Mode Enabled", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}