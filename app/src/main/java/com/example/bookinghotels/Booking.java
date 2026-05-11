package com.example.bookinghotels;

public class Booking {
    private String hotelName, city, address, checkIn, checkOut;
    private String roomNumber, roomType, extraServices, price, status;

    public Booking(String hotelName, String city, String address,
                   String checkIn, String checkOut, String roomNumber,
                   String roomType, String extraServices, String price, String status) {
        this.hotelName = hotelName;
        this.city = city;
        this.address = address;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.extraServices = extraServices;
        this.price = price;
        this.status = status;
    }

    public String getHotelName() { return hotelName; }
    public String getCity() { return city; }
    public String getAddress() { return address; }
    public String getCheckIn() { return checkIn; }
    public String getCheckOut() { return checkOut; }
    public String getRoomNumber() { return roomNumber; }
    public String getRoomType() { return roomType; }
    public String getExtraServices() { return extraServices; }
    public String getPrice() { return price; }
    public String getStatus() { return status; }
}