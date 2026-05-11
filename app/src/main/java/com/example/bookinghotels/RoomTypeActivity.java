package com.example.bookinghotels;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

public class RoomTypeActivity extends AppCompatActivity {
    private String hotelName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.room_type);

        hotelName = getIntent().getStringExtra("hotelName");

        findViewById(R.id.btnEconomy).setOnClickListener(v -> openRoomList("Эконом"));
        findViewById(R.id.btnStandard).setOnClickListener(v -> openRoomList("Стандарт"));
        findViewById(R.id.btnLuxe).setOnClickListener(v -> openRoomList("Люкс"));
        findViewById(R.id.btnPresident).setOnClickListener(v -> openRoomList("Президентский"));

        findViewById(R.id.btnProfile).setOnClickListener(v ->
                startActivity(new Intent(this, PersonalAccountActivity.class)));
    }

    private void openRoomList(String type) {
        Intent intent = new Intent(this, RoomListActivity.class);
        intent.putExtra("roomType", type);
        intent.putExtra("hotelName", hotelName);
        startActivity(intent);
    }
}