package com.camtravel.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "tours")
public class Tour {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @Column(nullable = false)
    private String title;

    @Column(length = 2000)
    private String description;

    private String destination;

    private String route;

    @Column(nullable = false)
    private BigDecimal price;

    private int capacity;

    private int enrolled;

    private String duration;

    private String imageUrl;

    private LocalDateTime startDate;

    // ✅ YENİ ALANLAR

    @Column(name = "transport_type")
    private String transportType;

    @Column(name = "from_city")
    private String fromCity;

    @Column(name = "to_city")
    private String toCity;

    // =========================
    // GETTER / SETTER
    // =========================

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(
            String title
    ) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(
            String description
    ) {
        this.description = description;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(
            String destination
    ) {
        this.destination = destination;
    }

    public String getRoute() {
        return route;
    }

    public void setRoute(
            String route
    ) {
        this.route = route;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(
            BigDecimal price
    ) {
        this.price = price;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(
            int capacity
    ) {
        this.capacity = capacity;
    }

    public int getEnrolled() {
        return enrolled;
    }

    public void setEnrolled(
            int enrolled
    ) {
        this.enrolled = enrolled;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(
            String duration
    ) {
        this.duration = duration;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(
            String imageUrl
    ) {
        this.imageUrl = imageUrl;
    }

    public LocalDateTime getStartDate() {
        return startDate;
    }

    public void setStartDate(
            LocalDateTime startDate
    ) {
        this.startDate = startDate;
    }

    // ✅ NEW GETTERS / SETTERS

    public String getTransportType() {
        return transportType;
    }

    public void setTransportType(
            String transportType
    ) {
        this.transportType = transportType;
    }

    public String getFromCity() {
        return fromCity;
    }

    public void setFromCity(
            String fromCity
    ) {
        this.fromCity = fromCity;
    }

    public String getToCity() {
        return toCity;
    }

    public void setToCity(
            String toCity
    ) {
        this.toCity = toCity;
    }
}