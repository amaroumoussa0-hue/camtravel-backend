package com.camtravel.dto;

import java.util.UUID;

public class PaymentRequest {

    // =========================
    // TOUR
    // =========================
    private UUID tourId;

    // =========================
    // CARD
    // =========================
    private String cardHolderName;

    private String cardNumber;

    private String expireMonth;

    private String expireYear;

    private String cvc;

    // =========================
    // CUSTOMER INFO
    // =========================
    private String firstName;

    private String lastName;

    private String email;

    private String phoneNumber;

    private String address;

    private String city;

    private String zipCode;

    // =========================
    // EMPTY CONSTRUCTOR
    // =========================
    public PaymentRequest() {
    }

    // =========================
    // TOUR ID
    // =========================
    public UUID getTourId() {
        return tourId;
    }

    public void setTourId(UUID tourId) {
        this.tourId = tourId;
    }

    // =========================
    // CARD HOLDER
    // =========================
    public String getCardHolderName() {
        return cardHolderName;
    }

    public void setCardHolderName(String cardHolderName) {
        this.cardHolderName = cardHolderName;
    }

    // =========================
    // CARD NUMBER
    // =========================
    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    // =========================
    // EXPIRE MONTH
    // =========================
    public String getExpireMonth() {
        return expireMonth;
    }

    public void setExpireMonth(String expireMonth) {
        this.expireMonth = expireMonth;
    }

    // =========================
    // EXPIRE YEAR
    // =========================
    public String getExpireYear() {
        return expireYear;
    }

    public void setExpireYear(String expireYear) {
        this.expireYear = expireYear;
    }

    // =========================
    // CVC
    // =========================
    public String getCvc() {
        return cvc;
    }

    public void setCvc(String cvc) {
        this.cvc = cvc;
    }

    // =========================
    // FIRST NAME
    // =========================
    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    // =========================
    // LAST NAME
    // =========================
    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    // =========================
    // EMAIL
    // =========================
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // =========================
    // PHONE NUMBER
    // =========================
    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    // =========================
    // ADDRESS
    // =========================
    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    // =========================
    // CITY
    // =========================
    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    // =========================
    // ZIP CODE
    // =========================
    public String getZipCode() {
        return zipCode;
    }

    public void setZipCode(String zipCode) {
        this.zipCode = zipCode;
    }
}