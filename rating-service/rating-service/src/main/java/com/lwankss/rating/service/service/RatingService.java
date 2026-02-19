package com.lwankss.rating.service.service;

import com.lwankss.rating.service.entities.Rating;

import java.util.List;

public interface RatingService {

    Rating addRating(Rating rating);

    Rating updateRating(Rating rating);

    void deleteRating(String ratingId);

    List<Rating> getAllRatingsOfHotel(String hotelId);

    List<Rating> getAllRatingsOfUser(String userId);

    List<Rating> getAllRatings();

    Rating getRating(String ratingId);
}
