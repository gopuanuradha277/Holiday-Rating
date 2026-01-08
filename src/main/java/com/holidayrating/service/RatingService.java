package com.holidayrating.service;


import com.holidayrating.entity.Rating;

import java.util.List;

public interface RatingService {
Rating saveRating(Rating rating);
List<Rating> getAllRatings();
List<Rating> getRatingsByPackageId(Long holidayPackageId);
}