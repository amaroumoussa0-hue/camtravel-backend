package com.camtravel.controller;

import com.camtravel.dto.DashboardDTO;

import com.camtravel.repository.BookingRepository;
import com.camtravel.repository.UserRepository;
import com.camtravel.repository.TourRepository;

import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import org.springframework.web.bind.annotation.DeleteMapping;

import org.springframework.web.bind.annotation.PathVariable;

import java.util.UUID;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final BookingRepository
            bookingRepository;

    private final UserRepository
            userRepository;

    private final TourRepository
            tourRepository;

    public AdminController(

            BookingRepository
                    bookingRepository,

            UserRepository
                    userRepository,

            TourRepository
                    tourRepository
    ) {

        this.bookingRepository =
                bookingRepository;

        this.userRepository =
                userRepository;

        this.tourRepository =
                tourRepository;
    }

    // =========================
    // DASHBOARD STATS
    // =========================

    @GetMapping("/dashboard")
    public ResponseEntity<DashboardDTO>
    getDashboardStats() {

        long users =
                userRepository.count();

        long bookings =
                bookingRepository.count();

        BigDecimal revenue =
                bookingRepository
                        .calculateTotalRevenue();

        long tours =
                tourRepository.count();

        if (revenue == null) {

            revenue =
                    BigDecimal.ZERO;
        }

        DashboardDTO stats =

                new DashboardDTO(

                        users,

                        bookings,

                        revenue,

                        tours
                );

        return ResponseEntity.ok(
                stats
        );
    }

    // =========================
    // RECENT BOOKINGS
    // =========================

    @GetMapping("/recent-bookings")
    public ResponseEntity<?> getRecentBookings() {

        return ResponseEntity.ok(

                bookingRepository
                        .findTop5ByOrderByBookingDateDesc()
        );
    }

    // =========================
// GET USERS
// =========================

    @GetMapping("/users")
    public ResponseEntity<?> getUsers() {

        return ResponseEntity.ok(

                userRepository.findAll()
        );
    }

// =========================
// DELETE USER
// =========================

    @DeleteMapping("/users/{id}")
    public ResponseEntity<?> deleteUser(

            @PathVariable UUID id
    ) {

        userRepository.deleteById(id);

        return ResponseEntity.ok(
                "User deleted"
        );
    }
}
