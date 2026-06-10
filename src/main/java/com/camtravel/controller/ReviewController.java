package com.camtravel.controller;

import com.camtravel.entity.Review;
import com.camtravel.entity.Tour;
import com.camtravel.entity.User;
import com.camtravel.repository.ReviewRepository;
import com.camtravel.repository.TourRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {

    private final ReviewRepository reviewRepository;
    private final TourRepository tourRepository;

    public ReviewController(ReviewRepository reviewRepository, TourRepository tourRepository) {
        this.reviewRepository = reviewRepository;
        this.tourRepository = tourRepository;
    }

    // ✅ Bir tura yorum ve puan ekle
    @PostMapping("/{tourId}")
    public ResponseEntity<?> addReview(@PathVariable UUID tourId,
                                       @RequestBody Review review,
                                       @AuthenticationPrincipal User currentUser) {

        // Önce turun var olup olmadığını kontrol et
        return tourRepository.findById(tourId).map(tour -> {
            review.setTour(tour);
            review.setUser(currentUser); // Yorumu yapan kişi
            Review savedReview = reviewRepository.save(review);
            return ResponseEntity.ok(savedReview);
        }).orElse(ResponseEntity.notFound().build());
    }

    // ✅ Bir turun altındaki tüm yorumları listele
    @GetMapping("/tour/{tourId}")
    public ResponseEntity<List<Review>> getTourReviews(@PathVariable UUID tourId) {
        List<Review> reviews = reviewRepository.findByTourId(tourId);
        return ResponseEntity.ok(reviews);
    }
}