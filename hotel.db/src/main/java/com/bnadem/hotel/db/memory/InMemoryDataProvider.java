package com.bnadem.hotel.db.memory;

import com.bnadem.hotel.db.api.DataProvider;
import com.bnadem.hotel.core.model.*;
import java.time.LocalDate;
import java.util.*;

public class InMemoryDataProvider implements DataProvider {
    private final Map<String, User> users = new HashMap<>();
    private final Map<Integer, Room> rooms = new HashMap<>();
    private final Map<Integer, Reservation> reservations = new HashMap<>();
    private final Map<Integer, Review> reviews = new HashMap<>();
    private int reservationSeq = 1;
    private int reviewSeq = 1;

    public InMemoryDataProvider() {
        users.put("admin", new User("admin", "admin", User.Role.ADMIN));
        users.put("reception", new User("reception", "reception", User.Role.RECEPTION));
        users.put("client", new User("client", "client", User.Role.CLIENT));
        rooms.put(101, new Room(101, "Deluxe", true));
        rooms.put(102, new Room(102, "Suite", true));
        rooms.put(201, new Room(201, "Standard", true));
        reservations.put(reservationSeq, new Reservation(reservationSeq++, "client", 101, LocalDate.now(), LocalDate.now().plusDays(2)));
        reviews.put(reviewSeq, new Review(reviewSeq++, "client", "Great stay!", Review.Type.REVIEW));
    }

    @Override
    public Optional<User> findUser(String username, String password) {
        User u = users.get(username);
        if (u != null && u.getPassword().equals(password)) return Optional.of(u);
        return Optional.empty();
    }

    @Override
    public List<Room> listRooms() { return new ArrayList<>(rooms.values()); }

    @Override
    public List<Reservation> listReservations() { return new ArrayList<>(reservations.values()); }

    @Override
    public List<Review> listReviews() { return new ArrayList<>(reviews.values()); }

    @Override
    public void addReservation(Reservation r) {
        reservations.put(r.getId(), r);
        Room room = rooms.get(r.getRoomId());
        if (room != null) room.setAvailable(false);
    }

    @Override
    public void addReview(Review r) { reviews.put(r.getId(), r); }

    @Override
    public void respondReview(int reviewId, String response) {
        Review r = reviews.get(reviewId);
        if (r != null) r.setResponse(response);
    }
}
