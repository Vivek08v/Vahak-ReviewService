package com.example.uberreviewservice.repositories;

import com.example.vahakentityservice.models.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {
    Integer countAllByRatingIsLessThanEqual(Integer rating);

    List<Review> findAllByRatingIsLessThanEqual(Integer rating);

    List<Review> findAllByCreatedAtBefore(Date date);

    @Query("SELECT r FROM Review r WHERE r.booking.id = :bookingId")
    Review findReviewByBookingId(Long bookingId);
}
