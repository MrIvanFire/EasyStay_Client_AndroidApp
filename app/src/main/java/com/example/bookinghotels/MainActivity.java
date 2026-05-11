package com.example.bookinghotels;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private BookingAdapter adapter;
    private List<Booking> bookingList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.my_bookings);

        recyclerView = findViewById(R.id.recyclerViewBookings);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        bookingList = new ArrayList<>();
        bookingList.add(new Booking(
                "Название отеля 1", "Омск", "г. Омск, Ленина 24",
                "10.09.2026", "12.09.2026", "101",
                "Стандарт", "Завтрак", "10000 руб.", "не подтверждено"
        ));

        adapter = new BookingAdapter(this, bookingList, new BookingAdapter.OnBookingActionListener() {
            @Override
            public void onCancel(Booking booking) {
                bookingList.remove(booking);
                adapter.notifyDataSetChanged();
            }

            @Override
            public void onLeaveFeedback(Booking booking) {
                Intent intent = new Intent(MainActivity.this, FeedbackActivity.class);
                startActivity(intent);
            }
        });
        recyclerView.setAdapter(adapter);

        findViewById(R.id.btnProfile).setOnClickListener(v ->
                startActivity(new Intent(this, PersonalAccountActivity.class)));
    }
}