package com.bnadem.hotel.services.api;

import com.bnadem.hotel.core.model.Reservation;
import com.bnadem.hotel.db.api.DataProvider;
import java.time.LocalDate;

public class BookingService {
    private final DataProvider data;
    private int seq = 1000;
    public BookingService(DataProvider data) { this.data = data; }

    public Reservation book(String username, int roomId, LocalDate start, LocalDate end) {
        Reservation r = new Reservation(seq++, username, roomId, start, end);
        data.addReservation(r);
        return r;
    }
}
