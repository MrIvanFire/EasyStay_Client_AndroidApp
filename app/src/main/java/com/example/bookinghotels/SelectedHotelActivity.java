package com.example.bookinghotels;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;

public class SelectedHotelActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.selected_hotel);

        String hotelName = getIntent().getStringExtra("hotelName");
        String city = getIntent().getStringExtra("hotelCity");
        String address = getIntent().getStringExtra("hotelAddress");
        String rating = getIntent().getStringExtra("hotelRating");

        TextView tvHotelTitle = findViewById(R.id.tvHotelTitle);
        tvHotelTitle.setText(hotelName != null ? hotelName : "Отель");


        MaterialButton btnBook = findViewById(R.id.btnBook);
        btnBook.setOnClickListener(v -> {
            Intent intent = new Intent(SelectedHotelActivity.this, RoomTypeActivity.class);
            intent.putExtra("hotelName", hotelName);
            startActivity(intent);
        });

        findViewById(R.id.btnProfile).setOnClickListener(v ->
                startActivity(new Intent(this, PersonalAccountActivity.class)));
    }
}