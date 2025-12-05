package com.bnadem.hotel.core.model;

import java.time.LocalDate;

public class Reservation {
    private final int id;
    private final String username;
    private final int roomId;
    private final LocalDate start;
    private final LocalDate end;

    public Reservation(int id, String username, int roomId, LocalDate start, LocalDate end) {
        this.id = id;
        this.username = username;
        this.roomId = roomId;
        this.start = start;
        this.end = end;
    }

    public int getId() { return id; }
    public String getUsername() { return username; }
    public int getRoomId() { return roomId; }
    public LocalDate getStart() { return start; }
    public LocalDate getEnd() { return end; }
}
