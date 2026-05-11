package com.example.bookinghotels;

public class Room {
    private String number;
    private String category;
    private int price;
    private String description;
    private boolean isSelected;

    public Room(String number, String category, int price, String description) {
        this.number = number;
        this.category = category;
        this.price = price;
        this.description = description;
        this.isSelected = false;
    }
    public String getNumber() { return number; }
    public String getCategory() { return category; }
    public int getPrice() { return price; }
    public String getDescription() { return description; }
    public boolean isSelected() { return isSelected; }

    public void setSelected(boolean selected) { isSelected = selected; }
}