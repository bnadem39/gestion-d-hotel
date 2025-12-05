package com.bnadem.hotel.core.model;

public class Room {
    private final int id;
    private final String type;
    private boolean available;

    public Room(int id, String type, boolean available) {
        this.id = id;
        this.type = type;
        this.available = available;
    }
    public int getId() { return id; }
    public String getType() { return type; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }
}
