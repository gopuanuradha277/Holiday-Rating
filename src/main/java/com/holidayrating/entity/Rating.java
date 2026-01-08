package com.holidayrating.entity;


import jakarta.persistence.*;


@Entity
@Table(name = "ratings")
public class Rating {


@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long ratingId;


private Long holidayPackageId;
private int rating;
private String feedback;


public Rating() {}


public Long getRatingId() {
return ratingId;
}


public void setRatingId(Long ratingId) {
this.ratingId = ratingId;
}


public Long getHolidayPackageId() {
return holidayPackageId;
}


public void setHolidayPackageId(Long holidayPackageId) {
this.holidayPackageId = holidayPackageId;
}


public int getRating() {
return rating;
}


public void setRating(int rating) {
this.rating = rating;
}


public String getFeedback() {
return feedback;
}


public void setFeedback(String feedback) {
this.feedback = feedback;
}
}