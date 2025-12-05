package com.bnadem.hotel.services.api;

import com.bnadem.hotel.core.model.Review;
import com.bnadem.hotel.db.api.DataProvider;

public class ReviewService {
    private final DataProvider data;
    private int seq = 2000;
    public ReviewService(DataProvider data) { this.data = data; }

    public Review submit(String username, String content, Review.Type type) {
        Review r = new Review(seq++, username, content, type);
        data.addReview(r);
        return r;
    }

    public void respond(int reviewId, String response) { data.respondReview(reviewId, response); }
}
