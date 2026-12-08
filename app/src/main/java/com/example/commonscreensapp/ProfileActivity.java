package com.example.commonscreensapp;

import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    private EditText etProfileName, etProfileEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        etProfileName = findViewById(R.id.etProfileName);
        etProfileEmail = findViewById(R.id.etProfileEmail);

        Button btnSave = findViewById(R.id.btnSaveProfile);
        Button btnBack = findViewById(R.id.btnBackDashboard);

        etProfileName.setText(AuthStorage.getName(this));
        etProfileEmail.setText(AuthStorage.getEmail(this));

        btnSave.setOnClickListener(v -> {
            String name = etProfileName.getText().toString().trim();
            String email = etProfileEmail.getText().toString().trim();

            if (name.isEmpty()) {
                etProfileName.setError("Name is required");
                etProfileName.requestFocus();
                return;
            }

            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                etProfileEmail.setError("Enter a valid email");
                etProfileEmail.requestFocus();
                return;
            }

            AuthStorage.updateProfile(this, name, email);

            Toast.makeText(this, "Profile saved!",
                    Toast.LENGTH_SHORT).show();
        });

        btnBack.setOnClickListener(v -> finish());
    }
}
