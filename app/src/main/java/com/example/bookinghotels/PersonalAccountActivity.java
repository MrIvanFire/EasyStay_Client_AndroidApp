package com.example.bookinghotels;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;

public class PersonalAccountActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.personal_account);

        SessionManager session = new SessionManager(this);
        if (!session.isLoggedIn()) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }

        ((TextView)findViewById(R.id.etFullName)).setText(session.getFullName());
        ((TextView)findViewById(R.id.etLogin)).setText(session.getLogin());
        ((TextView)findViewById(R.id.etEmail)).setText(session.getEmail());
        ((TextView)findViewById(R.id.etPhone)).setText("не указан");

        MaterialButton btnBookings = findViewById(R.id.btnBookings);
        btnBookings.setOnClickListener(v ->
                startActivity(new Intent(PersonalAccountActivity.this, MainActivity.class)));

        findViewById(R.id.tvHome).setOnClickListener(v -> {
            startActivity(new Intent(PersonalAccountActivity.this, SearchActivity.class));
        });
    }
}