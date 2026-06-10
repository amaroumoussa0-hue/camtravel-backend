package com.camtravel.service;

import com.camtravel.entity.Tour;

import com.camtravel.repository.TourRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class TourService {

    private final TourRepository
            tourRepository;

    public TourService(

            TourRepository
                    tourRepository
    ) {

        this.tourRepository =
                tourRepository;
    }

    // =========================
    // GET ALL TOURS
    // =========================

    public List<Tour> getAllTours() {

        return tourRepository.findAll();
    }

    // =========================
    // FILTER
    // =========================

    public List<Tour> getToursByType(
            String type
    ) {

        return tourRepository
                .findByTransportType(
                        type
                );
    }

    // =========================
    // SAVE TOUR
    // =========================

    public Tour saveTour(
            Tour tour
    ) {

        return tourRepository
                .save(tour);
    }

    // =========================
    // GET TOUR BY ID
    // =========================

    public Tour getTourById(
            UUID id
    ) {

        return tourRepository
                .findById(id)

                .orElseThrow(() ->

                        new RuntimeException(
                                "Tour not found"
                        )
                );
    }

    // =========================
    // DELETE TOUR
    // =========================

    public void deleteTour(
            String id
    ) {

        tourRepository.deleteById(

                UUID.fromString(id)
        );
    }
}