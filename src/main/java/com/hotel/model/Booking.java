package com.hotel.model;

import java.sql.Date;
import java.sql.Timestamp;

/**
 * Booking model class representing a hotel booking record.
 */
public class Booking {

    private int id;
    private String bookingRef;
    private String guestName;
    private String email;
    private String phone;
    private String roomType;
    private String roomNumber;
    private Date checkInDate;
    private Date checkOutDate;
    private int numGuests;
    private double totalAmount;
    private String specialRequests;
    private String bookingStatus;
    private Timestamp createdAt;
    private Timestamp updatedAt;

    // Default Constructor
    public Booking() {}

    // Parameterized Constructor
    public Booking(String guestName, String email, String phone, String roomType,
                   Date checkInDate, Date checkOutDate, int numGuests, String specialRequests) {
        this.guestName = guestName;
        this.email = email;
        this.phone = phone;
        this.roomType = roomType;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.numGuests = numGuests;
        this.specialRequests = specialRequests;
        this.bookingStatus = "Pending";
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getBookingRef() { return bookingRef; }
    public void setBookingRef(String bookingRef) { this.bookingRef = bookingRef; }

    public String getGuestName() { return guestName; }
    public void setGuestName(String guestName) { this.guestName = guestName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getRoomType() { return roomType; }
    public void setRoomType(String roomType) { this.roomType = roomType; }

    public String getRoomNumber() { return roomNumber; }
    public void setRoomNumber(String roomNumber) { this.roomNumber = roomNumber; }

    public Date getCheckInDate() { return checkInDate; }
    public void setCheckInDate(Date checkInDate) { this.checkInDate = checkInDate; }

    public Date getCheckOutDate() { return checkOutDate; }
    public void setCheckOutDate(Date checkOutDate) { this.checkOutDate = checkOutDate; }

    public int getNumGuests() { return numGuests; }
    public void setNumGuests(int numGuests) { this.numGuests = numGuests; }

    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }

    public String getSpecialRequests() { return specialRequests; }
    public void setSpecialRequests(String specialRequests) { this.specialRequests = specialRequests; }

    public String getBookingStatus() { return bookingStatus; }
    public void setBookingStatus(String bookingStatus) { this.bookingStatus = bookingStatus; }

    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }

    public Timestamp getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Timestamp updatedAt) { this.updatedAt = updatedAt; }

    /**
     * Calculate the number of nights between check-in and check-out.
     */
    public long getNumberOfNights() {
        if (checkInDate != null && checkOutDate != null) {
            long diff = checkOutDate.getTime() - checkInDate.getTime();
            return diff / (1000 * 60 * 60 * 24);
        }
        return 0;
    }

    @Override
    public String toString() {
        return "Booking{id=" + id + ", bookingRef='" + bookingRef + "', guestName='" + guestName +
               "', roomType='" + roomType + "', status='" + bookingStatus + "'}";
    }
}
