package com.example.bookinghotels;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;

public class SearchActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.hotel_search);

        MaterialButton btnSearch = findViewById(R.id.btnSearch);
        btnSearch.setOnClickListener(v -> {
            startActivity(new Intent(SearchActivity.this, SearchResultsActivity.class));
        });

        findViewById(R.id.btnProfile).setOnClickListener(v ->
                startActivity(new Intent(SearchActivity.this, PersonalAccountActivity.class)));
    }
}