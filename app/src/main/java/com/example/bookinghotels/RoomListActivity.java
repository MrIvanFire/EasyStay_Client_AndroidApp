package com.example.bookinghotels;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.ArrayList;
import java.util.List;

public class RoomListActivity extends AppCompatActivity implements RoomAdapter.OnRoomSelectedListener {
    private RecyclerView recyclerView;
    private RoomAdapter adapter;
    private List<Room> roomList;
    private Room selectedRoom;
    private MaterialButton btnBook;
    private String hotelName, roomType;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.room_list);

        hotelName = getIntent().getStringExtra("hotelName");
        roomType = getIntent().getStringExtra("roomType");

        recyclerView = findViewById(R.id.recyclerViewRooms);
        btnBook = findViewById(R.id.btnBook);
        TextView tvBack = findViewById(R.id.tvBackToTypes);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        loadRooms(roomType);
        adapter = new RoomAdapter(this, roomList, this);
        recyclerView.setAdapter(adapter);

        btnBook.setOnClickListener(v -> {
            if (selectedRoom != null) {
                Intent intent = new Intent(RoomListActivity.this, BookingActivity.class);
                intent.putExtra("selectedRoomNumber", selectedRoom.getNumber());
                intent.putExtra("selectedRoomPrice", selectedRoom.getPrice());
                intent.putExtra("hotelName", hotelName);
                startActivity(intent);
            } else {
                Toast.makeText(this, "Сначала выберите номер", Toast.LENGTH_SHORT).show();
            }
        });

        tvBack.setOnClickListener(v -> finish());
        findViewById(R.id.btnProfile).setOnClickListener(v ->
                startActivity(new Intent(this, PersonalAccountActivity.class)));
    }

    private void loadRooms(String type) {
        roomList = new ArrayList<>();
        if ("Эконом".equals(type)) {
            roomList.add(new Room("101", "Эконом", 800, "Бюджетный номер с основными удобствами."));
            roomList.add(new Room("102", "Эконом", 800, "Эконом-номер на двоих."));
        } else if ("Стандарт".equals(type)) {
            roomList.add(new Room("201", "Стандарт", 1200, "Просторный номер с двуспальной кроватью."));
            roomList.add(new Room("202", "Стандарт", 1200, "Уютный номер с видом на город."));
        } else if ("Люкс".equals(type)) {
            roomList.add(new Room("301", "Люкс", 3000, "Люкс с гостиной и джакузи."));
        } else if ("Президентский".equals(type)) {
            roomList.add(new Room("401", "Президентский", 5000, "Двухуровневый номер с панорамным видом."));
        } else {
            roomList.add(new Room("001", "Неизвестно", 1000, "Описание отсутствует."));
        }
    }

    @Override
    public void onRoomSelected(Room room) {
        selectedRoom = room;
        btnBook.setEnabled(true);
        btnBook.setText("Забронировать номер " + room.getNumber());
    }
}