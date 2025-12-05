package com.bnadem.hotel.db.api;

import com.bnadem.hotel.core.model.*;
import java.util.*;

public interface DataProvider {
    Optional<User> findUser(String username, String password);
    List<Room> listRooms();
    List<Reservation> listReservations();
    List<Review> listReviews();
    void addReservation(Reservation r);
    void addReview(Review r);
    void respondReview(int reviewId, String response);
}
