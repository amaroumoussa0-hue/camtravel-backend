package com.camtravel.repository;

import com.camtravel.entity.Tour;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface TourRepository
        extends JpaRepository<Tour, UUID> {

    List<Tour> findByTransportType(
            String transportType
    );
}