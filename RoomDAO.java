package com.hostel.dao;

import com.hostel.db.DBConnection;
import com.hostel.model.Room;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * RoomDAO.java
 * -------------------------------------------------
 * Data Access Object for the 'rooms' table.
 * Contains all CRUD operations using JDBC.
 * -------------------------------------------------
 */
public class RoomDAO {

    // ================================================================
    // CREATE — Insert a new room into the database
    // ================================================================
    public boolean addRoom(Room room) {
        String sql = "INSERT INTO rooms (room_number, room_type, capacity, occupied_beds, status) "
                   + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, room.getRoomNumber());
            ps.setString(2, room.getRoomType());
            ps.setInt(3, room.getCapacity());
            ps.setInt(4, room.getOccupiedBeds());
            ps.setString(5, room.getStatus());

            int rows = ps.executeUpdate();
            return rows > 0; // true if insert succeeded

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ================================================================
    // READ — Retrieve all rooms from the database
    // ================================================================
    public List<Room> getAllRooms() {
        List<Room> rooms = new ArrayList<>();
        String sql = "SELECT * FROM rooms ORDER BY room_id";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            // Map each row to a Room object
            while (rs.next()) {
                Room room = new Room(
                    rs.getInt("room_id"),
                    rs.getString("room_number"),
                    rs.getString("room_type"),
                    rs.getInt("capacity"),
                    rs.getInt("occupied_beds"),
                    rs.getString("status")
                );
                rooms.add(room);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return rooms;
    }

    // ================================================================
    // READ — Retrieve a single room by its ID
    // ================================================================
    public Room getRoomById(int id) {
        String sql = "SELECT * FROM rooms WHERE room_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Room(
                    rs.getInt("room_id"),
                    rs.getString("room_number"),
                    rs.getString("room_type"),
                    rs.getInt("capacity"),
                    rs.getInt("occupied_beds"),
                    rs.getString("status")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null; // Room not found
    }

    // ================================================================
    // UPDATE — Modify an existing room record
    // ================================================================
    public boolean updateRoom(Room room) {
        String sql = "UPDATE rooms SET room_number=?, room_type=?, capacity=?, "
                   + "occupied_beds=?, status=? WHERE room_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, room.getRoomNumber());
            ps.setString(2, room.getRoomType());
            ps.setInt(3, room.getCapacity());
            ps.setInt(4, room.getOccupiedBeds());
            ps.setString(5, room.getStatus());
            ps.setInt(6, room.getRoomId());

            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ================================================================
    // DELETE — Remove a room record by ID
    // ================================================================
    public boolean deleteRoom(int id) {
        String sql = "DELETE FROM rooms WHERE room_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
