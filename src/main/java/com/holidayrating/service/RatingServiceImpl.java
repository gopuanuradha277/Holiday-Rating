package com.holidayrating.service;

import com.holidayrating.entity.Rating;
import com.holidayrating.repository.RatingRepository;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class RatingServiceImpl implements RatingService {

    private static final Logger logger =
            LogManager.getLogger(RatingServiceImpl.class);

    @Autowired
    private RatingRepository ratingRepository;

    @Override
    public Rating saveRating(Rating rating) {

        logger.debug("Saving rating data to database");

        Rating saved = ratingRepository.save(rating);

        logger.info("Rating persisted successfully for HolidayPackageId: {}",
                rating.getHolidayPackageId());

        return saved;
    }
    @Override
    public List<Rating> getAllRatings() {
        logger.info("Fetching all ratings");
        return ratingRepository.findAll();
    }

    @Override
    public List<Rating> getRatingsByPackageId(Long holidayPackageId) {
        logger.info("Fetching ratings for HolidayPackageId: {}", holidayPackageId);
        return ratingRepository.findByHolidayPackageId(holidayPackageId);
    }

    
}
