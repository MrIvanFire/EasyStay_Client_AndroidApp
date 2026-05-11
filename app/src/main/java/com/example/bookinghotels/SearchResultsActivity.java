package com.example.bookinghotels;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class SearchResultsActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private HotelResultAdapter adapter;
    private List<HotelResult> hotelList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.search_result);

        recyclerView = findViewById(R.id.recyclerViewResults);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        hotelList = new ArrayList<>();
        hotelList.add(new HotelResult("Название отеля 1", "Омск", "4.74", "г. Омск, Ленина 24", 0));
        hotelList.add(new HotelResult("Grand Hotel", "Москва", "4.90", "г. Москва, Тверская 10", 0));
        hotelList.add(new HotelResult("Сказка", "Санкт-Петербург", "4.65", "г. СПб, Невский пр. 55", 0));

        adapter = new HotelResultAdapter(hotelList);
        recyclerView.setAdapter(adapter);

        adapter.setOnItemClickListener(hotel -> {
            Intent intent = new Intent(SearchResultsActivity.this, SelectedHotelActivity.class);
            intent.putExtra("hotelName", hotel.getName());
            intent.putExtra("hotelCity", hotel.getCity());
            intent.putExtra("hotelAddress", hotel.getAddress());
            intent.putExtra("hotelRating", hotel.getRating());
            startActivity(intent);
        });

        findViewById(R.id.btnProfile).setOnClickListener(v ->
                startActivity(new Intent(this, PersonalAccountActivity.class)));
    }
}