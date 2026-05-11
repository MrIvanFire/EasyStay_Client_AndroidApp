package com.example.bookinghotels;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class HotelResultAdapter extends RecyclerView.Adapter<HotelResultAdapter.HotelViewHolder> {

    private final List<HotelResult> hotelList;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(HotelResult hotel);
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }

    public HotelResultAdapter(List<HotelResult> hotelList) {
        this.hotelList = hotelList;
    }

    @NonNull
    @Override
    public HotelViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_hotel_result, parent, false);
        return new HotelViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull HotelViewHolder holder, int position) {
        HotelResult hotel = hotelList.get(position);

        holder.tvName.setText(hotel.getName());
        holder.tvCity.setText("Город: " + hotel.getCity());
        holder.tvRating.setText("Рейтинг: " + hotel.getRating());
        holder.tvAddress.setText("Адрес: " + hotel.getAddress());

        if (hotel.getImageResId() != 0) {
            holder.ivImage.setImageResource(hotel.getImageResId());
        } else {
            holder.ivImage.setImageResource(android.R.drawable.ic_menu_gallery);
        }

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(hotel);
            }
        });
    }

    @Override
    public int getItemCount() {
        return hotelList.size();
    }

    static class HotelViewHolder extends RecyclerView.ViewHolder {
        ImageView ivImage;
        TextView tvName, tvCity, tvRating, tvAddress;

        public HotelViewHolder(@NonNull View itemView) {
            super(itemView);
            ivImage = itemView.findViewById(R.id.ivHotelImage);
            tvName = itemView.findViewById(R.id.tvHotelName);
            tvCity = itemView.findViewById(R.id.tvCity);
            tvRating = itemView.findViewById(R.id.tvRating);
            tvAddress = itemView.findViewById(R.id.tvAddress);
        }
    }
}