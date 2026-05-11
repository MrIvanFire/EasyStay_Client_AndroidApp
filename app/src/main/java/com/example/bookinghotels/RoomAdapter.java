package com.example.bookinghotels;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class RoomAdapter extends RecyclerView.Adapter<RoomAdapter.RoomViewHolder> {

    private final List<Room> roomList;
    private final Context context;
    private OnRoomSelectedListener listener;

    public interface OnRoomSelectedListener {
        void onRoomSelected(Room room);
    }

    public RoomAdapter(Context context, List<Room> roomList, OnRoomSelectedListener listener) {
        this.context = context;
        this.roomList = roomList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public RoomViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_room, parent, false);
        return new RoomViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RoomViewHolder holder, int position) {
        Room room = roomList.get(position);

        holder.tvRoomNumber.setText(room.getNumber() + " Номер");
        holder.tvCategory.setText("Категория: " + room.getCategory());
        holder.tvPrice.setText("Цена за ночь: " + room.getPrice() + "руб");
        holder.tvDescription.setText(room.getDescription());

        if (room.isSelected()) {
            holder.btnSelectRoom.setText("Номер выбран");
            holder.btnSelectRoom.setBackgroundColor(Color.parseColor("#000000"));
        } else {
            holder.btnSelectRoom.setText("Выбрать номер");
            holder.btnSelectRoom.setBackgroundColor(Color.parseColor("#8B3DFF"));
        }

        holder.btnSelectRoom.setOnClickListener(v -> {
            for (Room r : roomList) {
                r.setSelected(false);
            }
            room.setSelected(true);
            notifyDataSetChanged();

            if (listener != null) {
                listener.onRoomSelected(room);
            }
        });
    }

    @Override
    public int getItemCount() {
        return roomList.size();
    }

    static class RoomViewHolder extends RecyclerView.ViewHolder {
        ImageView ivRoomImage;
        TextView tvRoomNumber, tvCategory, tvPrice, tvDescription;
        Button btnSelectRoom;

        public RoomViewHolder(@NonNull View itemView) {
            super(itemView);
            ivRoomImage = itemView.findViewById(R.id.ivRoomImage);
            tvRoomNumber = itemView.findViewById(R.id.tvRoomNumber);
            tvCategory = itemView.findViewById(R.id.tvCategory);
            tvPrice = itemView.findViewById(R.id.tvPrice);
            tvDescription = itemView.findViewById(R.id.tvDescription);
            btnSelectRoom = itemView.findViewById(R.id.btnSelectRoom);
        }
    }
}