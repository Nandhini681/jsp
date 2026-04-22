package com.hotel.dao;

import com.hotel.model.Booking;
import com.hotel.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Data Access Object for Booking operations.
 * Handles all CRUD operations for the bookings table.
 */
public class BookingDAO {

    // ==================== CREATE ====================

    /**
     * Inserts a new booking into the database.
     * @param booking the Booking object to insert
     * @return true if insertion was successful
     */
    public boolean createBooking(Booking booking) {
        String sql = "INSERT INTO bookings (booking_ref, guest_name, email, phone, room_type, " +
                     "check_in_date, check_out_date, num_guests, total_amount, special_requests, booking_status) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, generateBookingRef());
            ps.setString(2, booking.getGuestName());
            ps.setString(3, booking.getEmail());
            ps.setString(4, booking.getPhone());
            ps.setString(5, booking.getRoomType());
            ps.setDate(6, booking.getCheckInDate());
            ps.setDate(7, booking.getCheckOutDate());
            ps.setInt(8, booking.getNumGuests());
            ps.setDouble(9, booking.getTotalAmount());
            ps.setString(10, booking.getSpecialRequests());
            ps.setString(11, booking.getBookingStatus() != null ? booking.getBookingStatus() : "Pending");

            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            System.err.println("[BookingDAO.createBooking] Error: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // ==================== READ ====================

    /**
     * Retrieves all bookings from the database, ordered by creation time.
     * @return List of Booking objects
     */
    public List<Booking> getAllBookings() {
        List<Booking> bookings = new ArrayList<>();
        String sql = "SELECT * FROM bookings ORDER BY created_at DESC";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                bookings.add(mapResultSetToBooking(rs));
            }

        } catch (SQLException e) {
            System.err.println("[BookingDAO.getAllBookings] Error: " + e.getMessage());
            e.printStackTrace();
        }

        return bookings;
    }

    /**
     * Retrieves a single booking by its ID.
     * @param id the booking ID
     * @return Booking object or null if not found
     */
    public Booking getBookingById(int id) {
        String sql = "SELECT * FROM bookings WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToBooking(rs);
                }
            }

        } catch (SQLException e) {
            System.err.println("[BookingDAO.getBookingById] Error: " + e.getMessage());
            e.printStackTrace();
        }

        return null;
    }

    /**
     * Searches bookings by guest name, email, or booking reference.
     * @param keyword the search keyword
     * @return List of matching Booking objects
     */
    public List<Booking> searchBookings(String keyword) {
        List<Booking> bookings = new ArrayList<>();
        String sql = "SELECT * FROM bookings WHERE " +
                     "guest_name LIKE ? OR email LIKE ? OR booking_ref LIKE ? OR phone LIKE ? " +
                     "ORDER BY created_at DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            String pattern = "%" + keyword + "%";
            ps.setString(1, pattern);
            ps.setString(2, pattern);
            ps.setString(3, pattern);
            ps.setString(4, pattern);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    bookings.add(mapResultSetToBooking(rs));
                }
            }

        } catch (SQLException e) {
            System.err.println("[BookingDAO.searchBookings] Error: " + e.getMessage());
            e.printStackTrace();
        }

        return bookings;
    }

    /**
     * Filters bookings by status.
     * @param status the booking status to filter by
     * @return List of matching Booking objects
     */
    public List<Booking> getBookingsByStatus(String status) {
        List<Booking> bookings = new ArrayList<>();
        String sql = "SELECT * FROM bookings WHERE booking_status = ? ORDER BY created_at DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, status);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    bookings.add(mapResultSetToBooking(rs));
                }
            }

        } catch (SQLException e) {
            System.err.println("[BookingDAO.getBookingsByStatus] Error: " + e.getMessage());
            e.printStackTrace();
        }

        return bookings;
    }

    /**
     * Gets count of bookings grouped by status (for dashboard).
     * @return int[] {total, confirmed, pending, checkedIn, cancelled}
     */
    public int[] getBookingStats() {
        int[] stats = {0, 0, 0, 0, 0}; // total, confirmed, pending, checkedIn, cancelled
        String sql = "SELECT booking_status, COUNT(*) as cnt FROM bookings GROUP BY booking_status";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                String status = rs.getString("booking_status");
                int count = rs.getInt("cnt");
                stats[0] += count; // total
                switch (status) {
                    case "Confirmed":   stats[1] += count; break;
                    case "Pending":     stats[2] += count; break;
                    case "Checked-In":  stats[3] += count; break;
                    case "Cancelled":   stats[4] += count; break;
                }
            }

        } catch (SQLException e) {
            System.err.println("[BookingDAO.getBookingStats] Error: " + e.getMessage());
            e.printStackTrace();
        }

        return stats;
    }

    // ==================== UPDATE ====================

    /**
     * Updates an existing booking's details.
     * @param booking the Booking object with updated values
     * @return true if update was successful
     */
    public boolean updateBooking(Booking booking) {
        String sql = "UPDATE bookings SET guest_name=?, email=?, phone=?, room_type=?, " +
                     "check_in_date=?, check_out_date=?, num_guests=?, total_amount=?, " +
                     "special_requests=?, booking_status=? WHERE id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, booking.getGuestName());
            ps.setString(2, booking.getEmail());
            ps.setString(3, booking.getPhone());
            ps.setString(4, booking.getRoomType());
            ps.setDate(5, booking.getCheckInDate());
            ps.setDate(6, booking.getCheckOutDate());
            ps.setInt(7, booking.getNumGuests());
            ps.setDouble(8, booking.getTotalAmount());
            ps.setString(9, booking.getSpecialRequests());
            ps.setString(10, booking.getBookingStatus());
            ps.setInt(11, booking.getId());

            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            System.err.println("[BookingDAO.updateBooking] Error: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Updates only the status of a booking.
     * @param id     the booking ID
     * @param status the new status
     * @return true if update was successful
     */
    public boolean updateBookingStatus(int id, String status) {
        String sql = "UPDATE bookings SET booking_status=? WHERE id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            System.err.println("[BookingDAO.updateBookingStatus] Error: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // ==================== DELETE ====================

    /**
     * Deletes a booking by its ID.
     * @param id the booking ID to delete
     * @return true if deletion was successful
     */
    public boolean deleteBooking(int id) {
        String sql = "DELETE FROM bookings WHERE id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            System.err.println("[BookingDAO.deleteBooking] Error: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // ==================== HELPERS ====================

    /**
     * Maps a ResultSet row to a Booking object.
     */
    private Booking mapResultSetToBooking(ResultSet rs) throws SQLException {
        Booking b = new Booking();
        b.setId(rs.getInt("id"));
        b.setBookingRef(rs.getString("booking_ref"));
        b.setGuestName(rs.getString("guest_name"));
        b.setEmail(rs.getString("email"));
        b.setPhone(rs.getString("phone"));
        b.setRoomType(rs.getString("room_type"));
        b.setRoomNumber(rs.getString("room_number"));
        b.setCheckInDate(rs.getDate("check_in_date"));
        b.setCheckOutDate(rs.getDate("check_out_date"));
        b.setNumGuests(rs.getInt("num_guests"));
        b.setTotalAmount(rs.getDouble("total_amount"));
        b.setSpecialRequests(rs.getString("special_requests"));
        b.setBookingStatus(rs.getString("booking_status"));
        b.setCreatedAt(rs.getTimestamp("created_at"));
        b.setUpdatedAt(rs.getTimestamp("updated_at"));
        return b;
    }

    /**
     * Generates a unique booking reference number.
     * Format: HBS-YEAR-XXXX
     */
    private String generateBookingRef() {
        int year = java.time.Year.now().getValue();
        int rand = new Random().nextInt(9000) + 1000;
        return "HBS-" + year + "-" + rand;
    }
}
