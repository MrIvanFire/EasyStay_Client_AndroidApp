package com.example.bookinghotels;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.List;

public class BookingAdapter extends RecyclerView.Adapter<BookingAdapter.BookingViewHolder> {

    public interface OnBookingActionListener {
        void onCancel(Booking booking);
        void onLeaveFeedback(Booking booking);
    }

    private List<Booking> bookings;
    private Context context;
    private OnBookingActionListener listener;

    public BookingAdapter(Context context, List<Booking> bookings, OnBookingActionListener listener) {
        this.context = context;
        this.bookings = bookings;
        this.listener = listener;
    }

    @NonNull
    @Override
    public BookingViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_booking, parent, false);
        return new BookingViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BookingViewHolder holder, int position) {
        Booking booking = bookings.get(position);
        holder.tvHotelName.setText(booking.getHotelName());
        holder.tvCity.setText("Город: " + booking.getCity());
        holder.tvAddress.setText("Адрес: " + booking.getAddress());
        holder.tvDates.setText(booking.getCheckIn() + " - " + booking.getCheckOut());
        holder.tvRoom.setText("Номер: " + booking.getRoomNumber());
        holder.tvType.setText("Тип: " + booking.getRoomType());
        holder.tvServices.setText("Услуги: " + booking.getExtraServices());
        holder.tvPrice.setText("Сумма: " + booking.getPrice());
        holder.tvStatus.setText("Статус: " + booking.getStatus());

        holder.btnCancel.setOnClickListener(v -> {
            if (listener != null) listener.onCancel(booking);
        });
        holder.btnReview.setOnClickListener(v -> {
            if (listener != null) listener.onLeaveFeedback(booking);
        });
    }

    @Override
    public int getItemCount() { return bookings.size(); }

    static class BookingViewHolder extends RecyclerView.ViewHolder {
        TextView tvHotelName, tvCity, tvAddress, tvDates, tvRoom, tvType, tvServices, tvPrice, tvStatus;
        MaterialButton btnCancel, btnReview;

        BookingViewHolder(@NonNull View itemView) {
            super(itemView);
            tvHotelName = itemView.findViewById(R.id.tvHotelName);
            tvCity = itemView.findViewById(R.id.tvCity);
            tvAddress = itemView.findViewById(R.id.tvAddress);
            tvDates = itemView.findViewById(R.id.tvDates);
            tvRoom = itemView.findViewById(R.id.tvRoom);
            tvType = itemView.findViewById(R.id.tvType);
            tvServices = itemView.findViewById(R.id.tvServices);
            tvPrice = itemView.findViewById(R.id.tvPrice);
            tvStatus = itemView.findViewById(R.id.tvStatus);
            btnCancel = itemView.findViewById(R.id.btnCancel);
            btnReview = itemView.findViewById(R.id.btnReview);
        }
    }
}