package com.example.uberreviewservice.services;

import com.example.vahakentityservice.models.Review;
import com.example.vahakentityservice.models.Booking;
import com.example.vahakentityservice.models.BookingStatus;
import com.example.uberreviewservice.repositories.ReviewRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class ReviewServiceImple implements ReviewService, CommandLineRunner {

    private final ReviewRepository reviewRepository;

    public ReviewServiceImple(ReviewRepository reviewRepository){
        this.reviewRepository = reviewRepository;
    }

    @Override
    public Optional<Review> findReviewById(Long id) {
        return reviewRepository.findById(id);
    }

    @Override
    public List<Review> findAllReviews() {
        return reviewRepository.findAll();
    }

    @Override
    public boolean deleteReviewById(Long id) {
        try{
            reviewRepository.deleteById(id);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("****************ReviewService**********************");


        Booking b = Booking.builder()
                .bookingStatus(BookingStatus.IN_RIDE)
//                .driverReview(r)
                .startTime(new Date())
                .endTime(new Date())
                .build();

        Review r = Review.builder()
                .content("Amazing Ride quality")
                .rating(4.0)
                .booking(b)  // this is parent(b),so either use .save() on b first or use cascade
                .build();    // which first inserts the entity on which save is called then the associated/composed entity
                             // coz, order of object creation != order of DB insertion

        System.out.println(r);
//        bookingRepository.save(b);
//        reviewRepository.save(r);

        List<Review> allReviews = reviewRepository.findAll();

        for(Review rev: allReviews){
            System.out.println(rev);
        }
    }
}
