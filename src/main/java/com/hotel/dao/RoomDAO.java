package com.hotel.dao;

import com.hotel.model.Room;
import com.hotel.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Room operations.
 */
public class RoomDAO {

    /**
     * Gets all rooms from the database.
     */
    public List<Room> getAllRooms() {
        List<Room> rooms = new ArrayList<>();
        String sql = "SELECT * FROM rooms ORDER BY room_type, room_number";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                rooms.add(mapResultSetToRoom(rs));
            }

        } catch (SQLException e) {
            System.err.println("[RoomDAO.getAllRooms] Error: " + e.getMessage());
            e.printStackTrace();
        }

        return rooms;
    }

    /**
     * Gets rooms filtered by type.
     */
    public List<Room> getRoomsByType(String roomType) {
        List<Room> rooms = new ArrayList<>();
        String sql = "SELECT * FROM rooms WHERE room_type = ? AND status = 'Available'";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, roomType);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    rooms.add(mapResultSetToRoom(rs));
                }
            }

        } catch (SQLException e) {
            System.err.println("[RoomDAO.getRoomsByType] Error: " + e.getMessage());
            e.printStackTrace();
        }

        return rooms;
    }

    /**
     * Gets the price per night for a given room type.
     */
    public double getPriceByRoomType(String roomType) {
        String sql = "SELECT price_per_night FROM rooms WHERE room_type = ? LIMIT 1";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, roomType);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getDouble("price_per_night");
                }
            }

        } catch (SQLException e) {
            System.err.println("[RoomDAO.getPriceByRoomType] Error: " + e.getMessage());
        }

        return 0;
    }

    private Room mapResultSetToRoom(ResultSet rs) throws SQLException {
        Room r = new Room();
        r.setId(rs.getInt("id"));
        r.setRoomNumber(rs.getString("room_number"));
        r.setRoomType(rs.getString("room_type"));
        r.setPricePerNight(rs.getDouble("price_per_night"));
        r.setCapacity(rs.getInt("capacity"));
        r.setDescription(rs.getString("description"));
        r.setAmenities(rs.getString("amenities"));
        r.setStatus(rs.getString("status"));
        return r;
    }
}
