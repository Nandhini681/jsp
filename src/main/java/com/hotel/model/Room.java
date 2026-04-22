package com.hotel.model;

/**
 * Room model class representing a hotel room.
 */
public class Room {

    private int id;
    private String roomNumber;
    private String roomType;
    private double pricePerNight;
    private int capacity;
    private String description;
    private String amenities;
    private String status;

    public Room() {}

    public Room(String roomNumber, String roomType, double pricePerNight, int capacity,
                String description, String amenities) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.pricePerNight = pricePerNight;
        this.capacity = capacity;
        this.description = description;
        this.amenities = amenities;
        this.status = "Available";
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getRoomNumber() { return roomNumber; }
    public void setRoomNumber(String roomNumber) { this.roomNumber = roomNumber; }

    public String getRoomType() { return roomType; }
    public void setRoomType(String roomType) { this.roomType = roomType; }

    public double getPricePerNight() { return pricePerNight; }
    public void setPricePerNight(double pricePerNight) { this.pricePerNight = pricePerNight; }

    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getAmenities() { return amenities; }
    public void setAmenities(String amenities) { this.amenities = amenities; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getFormattedPrice() {
        return String.format("₹%.2f", pricePerNight);
    }

    @Override
    public String toString() {
        return "Room{roomNumber='" + roomNumber + "', type='" + roomType + "', price=" + pricePerNight + "}";
    }
}
