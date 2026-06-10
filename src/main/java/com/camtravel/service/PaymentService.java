package com.camtravel.service;

import com.camtravel.dto.PaymentRequest;
import com.camtravel.entity.Booking;
import com.camtravel.entity.Tour;
import com.camtravel.repository.BookingRepository;

import com.iyzipay.Options;
import com.iyzipay.model.Address;
import com.iyzipay.model.BasketItem;
import com.iyzipay.model.BasketItemType;
import com.iyzipay.model.Buyer;
import com.iyzipay.model.Currency;
import com.iyzipay.model.Locale;
import com.iyzipay.model.Payment;
import com.iyzipay.model.PaymentCard;

import com.iyzipay.request.CreatePaymentRequest;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

import java.time.LocalDateTime;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class PaymentService {

    private final Options options;

    private final EmailService emailService;

    private final BookingRepository bookingRepository;

    public PaymentService(
            Options options,
            EmailService emailService,
            BookingRepository bookingRepository
    ) {
        this.options = options;
        this.emailService = emailService;
        this.bookingRepository = bookingRepository;
    }

    public boolean processPayment(
            PaymentRequest request,
            Tour tour
    ) {

        try {

            System.out.println("=== PAYMENT SERVICE ===");

            System.out.println("EMAIL => " + request.getEmail());

            // =========================
            // IYZICO PAYMENT REQUEST
            // =========================
            CreatePaymentRequest iyzicoRequest =
                    new CreatePaymentRequest();

            iyzicoRequest.setLocale(
                    Locale.TR.getValue()
            );

            iyzicoRequest.setConversationId(
                    UUID.randomUUID().toString()
            );

            // =========================
            // PRICE
            // =========================
            BigDecimal price =
                    tour.getPrice()
                            .setScale(
                                    2,
                                    RoundingMode.HALF_UP
                            );

            iyzicoRequest.setPrice(price);

            iyzicoRequest.setPaidPrice(price);

            iyzicoRequest.setCurrency(
                    Currency.TRY.name()
            );

            iyzicoRequest.setInstallment(1);

            // =========================
            // CARD
            // =========================
            PaymentCard paymentCard =
                    new PaymentCard();

            paymentCard.setCardHolderName(
                    request.getCardHolderName()
            );

            paymentCard.setCardNumber(
                    request.getCardNumber()
            );

            paymentCard.setExpireMonth(
                    request.getExpireMonth()
            );

            paymentCard.setExpireYear(
                    request.getExpireYear()
            );

            paymentCard.setCvc(
                    request.getCvc()
            );

            paymentCard.setRegisterCard(0);

            iyzicoRequest.setPaymentCard(
                    paymentCard
            );

            // =========================
            // BUYER
            // =========================
            Buyer buyer = new Buyer();

            buyer.setId(
                    "USER-" + UUID.randomUUID()
            );

            buyer.setName(
                    request.getFirstName()
            );

            buyer.setSurname(
                    request.getLastName()
            );

            buyer.setEmail(
                    request.getEmail()
            );

            buyer.setGsmNumber(
                    request.getPhoneNumber()
            );

            buyer.setIdentityNumber(
                    "11111111111"
            );

            buyer.setRegistrationAddress(
                    request.getAddress()
            );

            buyer.setIp(
                    "127.0.0.1"
            );

            buyer.setCity(
                    request.getCity()
            );

            buyer.setCountry(
                    "Turkey"
            );

            buyer.setZipCode(
                    request.getZipCode()
            );

            iyzicoRequest.setBuyer(
                    buyer
            );

            // =========================
            // ADDRESS
            // =========================
            Address address =
                    new Address();

            address.setContactName(
                    request.getFirstName()
                            + " "
                            + request.getLastName()
            );

            address.setCity(
                    request.getCity()
            );

            address.setCountry(
                    "Turkey"
            );

            address.setAddress(
                    request.getAddress()
            );

            address.setZipCode(
                    request.getZipCode()
            );

            iyzicoRequest.setBillingAddress(
                    address
            );

            iyzicoRequest.setShippingAddress(
                    address
            );

            // =========================
            // BASKET
            // =========================
            List<BasketItem> basketItems =
                    new ArrayList<>();

            BasketItem basketItem =
                    new BasketItem();

            basketItem.setId(
                    String.valueOf(
                            tour.getId()
                    )
            );

            basketItem.setName(
                    tour.getTitle()
            );

            basketItem.setCategory1(
                    "Travel"
            );

            basketItem.setItemType(
                    BasketItemType.VIRTUAL.name()
            );

            basketItem.setPrice(
                    price
            );

            basketItems.add(
                    basketItem
            );

            iyzicoRequest.setBasketItems(
                    basketItems
            );

            // =========================
            // PAYMENT
            // =========================
            Payment payment =
                    Payment.create(
                            iyzicoRequest,
                            options
                    );

            System.out.println(
                    "IYZICO STATUS => "
                            + payment.getStatus()
            );

            System.out.println(
                    "IYZICO ERROR => "
                            + payment.getErrorMessage()
            );

            // =========================
            // SUCCESS
            // =========================
            if (
                    payment.getStatus() != null
                            &&
                            payment.getStatus()
                                    .equalsIgnoreCase(
                                            "success"
                                    )
            ) {

                System.out.println(
                        "PAYMENT SUCCESS"
                );

                // =========================
                // SAVE BOOKING
                // =========================
                Booking booking =
                        new Booking();

                booking.setTour(
                        tour
                );

                booking.setBookingDate(
                        LocalDateTime.now()
                );

                booking.setStatus(
                        "CONFIRMED"
                );

                bookingRepository.save(
                        booking
                );

                System.out.println(
                        "BOOKING SAVED"
                );

                // =========================
                // SEND MAIL
                // =========================
                String fullName =
                        request.getFirstName()
                                + " "
                                + request.getLastName();

                System.out.println(
                        "MAIL GONDERMEYE GIRIYOR"
                );

                emailService.sendBookingConfirmation(
                        request.getEmail(),
                        fullName,
                        tour.getTitle(),
                        price.toString()
                );

                System.out.println(
                        "MAIL GONDERILDI"
                );

                return true;
            }

            // =========================
            // PAYMENT FAILED
            // =========================
            System.out.println(
                    "PAYMENT FAILED"
            );

            return false;

        } catch (Exception e) {

            System.out.println(
                    "PAYMENT ERROR => "
                            + e.getMessage()
            );

            e.printStackTrace();

            return false;
        }
    }
}