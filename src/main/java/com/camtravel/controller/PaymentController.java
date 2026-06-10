package com.camtravel.controller;

import com.camtravel.dto.PaymentRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
@CrossOrigin(origins = "*")
public class PaymentController {

    @PostMapping
    public ResponseEntity<?> makePayment(@RequestBody PaymentRequest request) {

        // DEBUG
        System.out.println("Ödeme isteği geldi:");
        System.out.println("TourId: " + request.getTourId());
        System.out.println("Kart: " + request.getCardNumber());

        // SAHTE BAŞARILI ÖDEME
        return ResponseEntity.ok("Ödeme başarılı");
    }
}