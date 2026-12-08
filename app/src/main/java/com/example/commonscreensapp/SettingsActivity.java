package com.example.commonscreensapp;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CompoundButton;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

public class SettingsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        CompoundButton switchDarkMode =
                findViewById(R.id.switchDarkMode);
        Button btnBack = findViewById(R.id.btnBack);

        SharedPreferences preferences =
                getSharedPreferences("AppSettings", MODE_PRIVATE);

        boolean darkMode = preferences.getBoolean("darkMode", false);
        if (switchDarkMode != null) {
            switchDarkMode.setChecked(darkMode);

            switchDarkMode.setOnCheckedChangeListener((button, enabled) -> {
                preferences.edit()
                        .putBoolean("darkMode", enabled)
                        .apply();

                AppCompatDelegate.setDefaultNightMode(
                        enabled
                                ? AppCompatDelegate.MODE_NIGHT_YES
                                : AppCompatDelegate.MODE_NIGHT_NO
                );
            });
        }

        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }
    }
}
