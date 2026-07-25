package com.hostel.model;

/**
 * Room.java
 * -------------------------------------------------
 * Plain Java Object (POJO) representing a hostel room.
 * Each field maps to a column in the 'rooms' table.
 * -------------------------------------------------
 */
public class Room {

    private int    roomId;       // AUTO_INCREMENT primary key
    private String roomNumber;   // e.g. "101"
    private String roomType;     // e.g. "Single", "Double"
    private int    capacity;     // Max beds
    private int    occupiedBeds; // Current occupancy
    private String status;       // "Available" or "Full"

    // ---------- Default constructor ----------
    public Room() {}

    // ---------- Parameterised constructor ----------
    public Room(int roomId, String roomNumber, String roomType,
                int capacity, int occupiedBeds, String status) {
        this.roomId       = roomId;
        this.roomNumber   = roomNumber;
        this.roomType     = roomType;
        this.capacity     = capacity;
        this.occupiedBeds = occupiedBeds;
        this.status       = status;
    }

    // ---------- Getters ----------
    public int    getRoomId()       { return roomId; }
    public String getRoomNumber()   { return roomNumber; }
    public String getRoomType()     { return roomType; }
    public int    getCapacity()     { return capacity; }
    public int    getOccupiedBeds() { return occupiedBeds; }
    public String getStatus()       { return status; }

    // ---------- Setters ----------
    public void setRoomId(int roomId)             { this.roomId = roomId; }
    public void setRoomNumber(String roomNumber)   { this.roomNumber = roomNumber; }
    public void setRoomType(String roomType)       { this.roomType = roomType; }
    public void setCapacity(int capacity)          { this.capacity = capacity; }
    public void setOccupiedBeds(int occupiedBeds)  { this.occupiedBeds = occupiedBeds; }
    public void setStatus(String status)           { this.status = status; }

    @Override
    public String toString() {
        return "Room{id=" + roomId + ", number=" + roomNumber + ", type=" + roomType
             + ", capacity=" + capacity + ", occupied=" + occupiedBeds + ", status=" + status + "}";
    }
}
