package com.example.bookinghotels;

import android.content.Intent;
import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;

public class BookingActivity extends AppCompatActivity {
    private CheckBox cbBreakfast, cbPool, cbTransfer;
    private TextView tvTotalPrice;
    private MaterialButton btnPay;
    private int basePrice;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking);

        basePrice = getIntent().getIntExtra("selectedRoomPrice", 2000);
        String roomNumber = getIntent().getStringExtra("selectedRoomNumber");
        String hotelName = getIntent().getStringExtra("hotelName");

        cbBreakfast = findViewById(R.id.cbBreakfast);
        cbPool = findViewById(R.id.cbPool);
        cbTransfer = findViewById(R.id.cbTransfer);
        tvTotalPrice = findViewById(R.id.tvTotalPrice);
        btnPay = findViewById(R.id.btnPay);

        CheckBox.OnCheckedChangeListener listener = (buttonView, isChecked) -> {
            int total = basePrice;
            if (cbBreakfast.isChecked()) total += 500;
            if (cbPool.isChecked()) total += 300;
            if (cbTransfer.isChecked()) total += 1000;
            tvTotalPrice.setText(total + " руб.");
        };

        cbBreakfast.setOnCheckedChangeListener(listener);
        cbPool.setOnCheckedChangeListener(listener);
        cbTransfer.setOnCheckedChangeListener(listener);

        TextView tvRoom = findViewById(R.id.etRoomNumber);
        tvRoom.setText(roomNumber != null ? roomNumber : "201");

        btnPay.setOnClickListener(v -> {
            Toast.makeText(this, "Переход к оплате", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(BookingActivity.this, ReservationActivity.class);
            intent.putExtra("totalPrice", tvTotalPrice.getText().toString());
            startActivity(intent);
        });

        findViewById(R.id.btnProfile).setOnClickListener(v ->
                startActivity(new Intent(this, PersonalAccountActivity.class)));
    }
}