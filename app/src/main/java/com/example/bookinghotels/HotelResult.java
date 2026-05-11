package com.example.bookinghotels;

public class HotelResult {
    private String name;
    private String city;
    private String rating;
    private String address;
    private int imageResId;

    public HotelResult(String name, String city, String rating, String address, int imageResId) {
        this.name = name;
        this.city = city;
        this.rating = rating;
        this.address = address;
        this.imageResId = imageResId;
    }

    public String getName() { return name; }
    public String getCity() { return city; }
    public String getRating() { return rating; }
    public String getAddress() { return address; }
    public int getImageResId() { return imageResId; }
}