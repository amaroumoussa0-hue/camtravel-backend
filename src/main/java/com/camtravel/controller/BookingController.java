package com.camtravel.controller;

import com.camtravel.entity.Booking;
import com.camtravel.repository.BookingRepository;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import com.camtravel.service.BookingService;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin(origins = "*")
public class BookingController {

    private final BookingRepository bookingRepository;

    private final BookingService bookingService;

    public BookingController(

            BookingRepository bookingRepository,

            BookingService bookingService
    ) {

        this.bookingRepository =
                bookingRepository;

        this.bookingService =
                bookingService;
    }

    // =========================
    // GET ALL BOOKINGS
    // =========================

    @GetMapping
    public ResponseEntity<?> getAllBookings() {

        return ResponseEntity.ok(
                bookingRepository.findAll()
        );
    }

    // =========================
    // UPDATE BOOKING STATUS
    // =========================
    @PutMapping("/{id}/status")
    public ResponseEntity<?> updateStatus(

            @PathVariable String id,

            @RequestParam String status
    ) {

        System.out.println("REQUEST ID => " + id);

        System.out.println("ALL BOOKINGS:");

        bookingRepository.findAll().forEach(b -> {

            System.out.println(
                    "DB ID => " + b.getId()
            );

            if (b.getId().toString().equals(id)) {

                b.setStatus(status);

                bookingRepository.save(b);

                System.out.println(
                        "UPDATED!"
                );
            }
        });

        return ResponseEntity.ok(
                "Updated"
        );
    }
    // =========================
    // DELETE BOOKING
    // =========================

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteBooking(

            @PathVariable String id
    ) {

        try {

            UUID bookingId =
                    UUID.fromString(id);

            bookingRepository
                    .deleteById(bookingId);

            return ResponseEntity.ok(
                    "Booking deleted"
            );

        } catch (Exception e) {

            return ResponseEntity
                    .badRequest()
                    .body(e.getMessage());
        }
    }
}