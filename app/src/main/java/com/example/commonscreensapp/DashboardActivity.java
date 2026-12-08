package com.example.commonscreensapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    private TextView tvWelcomeName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        tvWelcomeName = findViewById(R.id.tvWelcomeName);
        TextView cardProfile = findViewById(R.id.cardProfile);
        TextView cardSettings = findViewById(R.id.cardSettings);
        TextView cardSecurity = findViewById(R.id.cardSecurity);
        TextView cardHelp = findViewById(R.id.cardHelp);
        ImageView ivProfile = findViewById(R.id.ivProfile);
        Button btnLogout = findViewById(R.id.btnLogout);

        updateWelcomeMessage();

        if (cardProfile != null) {
            cardProfile.setOnClickListener(v ->
                    startActivity(new Intent(this, ProfileActivity.class)));
        }

        if (cardSettings != null) {
            cardSettings.setOnClickListener(v ->
                    startActivity(new Intent(this, SettingsActivity.class)));
        }

        if (cardSecurity != null) {
            cardSecurity.setOnClickListener(v ->
                    Toast.makeText(this, "Security settings coming soon!", Toast.LENGTH_SHORT).show());
        }

        if (cardHelp != null) {
            cardHelp.setOnClickListener(v ->
                    Toast.makeText(this, "Help & Support coming soon!", Toast.LENGTH_SHORT).show());
        }

        if (ivProfile != null) {
            ivProfile.setOnClickListener(v ->
                    startActivity(new Intent(this, ProfileActivity.class)));
        }

        if (btnLogout != null) {
            btnLogout.setOnClickListener(v -> {
                AuthStorage.logout(this);
                Intent intent = new Intent(this, LoginActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK |
                        Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
            });
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateWelcomeMessage();
    }

    private void updateWelcomeMessage() {
        if (tvWelcomeName != null) {
            String name = AuthStorage.getName(this);
            if (!name.isEmpty()) {
                tvWelcomeName.setText("Hello, " + name + "!");
            } else {
                tvWelcomeName.setText("Hello, Welcome!");
            }
        }
    }
}
