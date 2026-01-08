package com.holidayrating.controller;

import com.holidayrating.entity.Rating;
import com.holidayrating.service.RatingService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/ratings")
public class RatingController {

    private static final Logger logger =
            LogManager.getLogger(RatingController.class);

    @Autowired
    private RatingService ratingService;

    @PostMapping
    public Rating submitRating(@RequestBody Rating rating) {

        logger.info("Received rating request for HolidayPackageId: {}",
                rating.getHolidayPackageId());

        Rating savedRating = ratingService.saveRating(rating);

        logger.info("Rating saved successfully with RatingId: {}",
                savedRating.getRatingId());

        return savedRating;
    }
    @GetMapping
    public List<Rating> getAllRatings() {
        return ratingService.getAllRatings();
    }

    @GetMapping("/package/{holidayPackageId}")
    public List<Rating> getRatingsByPackageId(
            @PathVariable Long holidayPackageId) {

        return ratingService.getRatingsByPackageId(holidayPackageId);
    }

}
