package com.camtravel.controller;

import com.camtravel.entity.Tour;
import com.camtravel.service.FileUploadService;
import com.camtravel.service.TourService;

import com.fasterxml.jackson.databind.ObjectMapper;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/tours")
@CrossOrigin(origins = "*")
public class TourController {

    private final TourService tourService;

    private final FileUploadService fileUploadService;

    public TourController(

            TourService tourService,

            FileUploadService fileUploadService

    ) {

        this.tourService = tourService;

        this.fileUploadService =
                fileUploadService;
    }

    // =========================
    // GET TOURS
    // =========================

    @GetMapping
    public List<Tour> getAll(

            @RequestParam(
                    required = false
            ) String type

    ) {

        // ✅ FILTER

        if (type != null) {

            return tourService
                    .getToursByType(type);
        }

        // ✅ ALL TOURS

        return tourService
                .getAllTours();
    }

    // =========================
// CREATE TOUR
// =========================

    @PostMapping
    public ResponseEntity<Tour> create(

            @RequestParam("tour")
            String tourJson,

            @RequestParam("image")
            MultipartFile file

    ) throws IOException {

        // JSON → OBJECT

        ObjectMapper objectMapper =
                new ObjectMapper();

        Tour tour =
                objectMapper.readValue(
                        tourJson,
                        Tour.class
                );

        // CLOUDINARY

        String imageUrl =
                fileUploadService
                        .uploadFile(file);

        // SAVE IMAGE URL

        tour.setImageUrl(imageUrl);

        // SAVE TOUR

        Tour savedTour =
                tourService.saveTour(tour);

        return ResponseEntity.ok(
                savedTour
        );
    }

    // =========================
// DELETE TOUR
// =========================
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTour(

            @PathVariable String id
    ) {

        tourService.deleteTour(id);

        return ResponseEntity.ok(
                "Tour deleted"
        );
    }

    // =========================
// UPDATE TOUR
// =========================

    @PutMapping("/{id}")
    public ResponseEntity<Tour> updateTour(

            @PathVariable String id,

            @RequestBody Tour updatedTour
    ) {

        Tour existingTour =

                tourService
                        .getTourById(

                                java.util.UUID
                                        .fromString(id)
                        );

        existingTour.setTitle(
                updatedTour.getTitle()
        );

        existingTour.setDestination(
                updatedTour.getDestination()
        );

        existingTour.setPrice(
                updatedTour.getPrice()
        );

        existingTour.setTransportType(
                updatedTour.getTransportType()
        );

        Tour savedTour =

                tourService
                        .saveTour(
                                existingTour
                        );

        return ResponseEntity.ok(
                savedTour
        );
    }
}