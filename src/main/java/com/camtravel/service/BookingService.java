package com.camtravel.service;

import com.camtravel.entity.Booking;
import com.camtravel.entity.User; // User entity'sini import etmeyi unutma
import com.camtravel.repository.BookingRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;

    public BookingService(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    // ✅ REZERVASYONU KAYDET (Ödeme sonrası çalışır)
    public Booking save(Booking booking) {
        return bookingRepository.save(booking);
    }

    // ✅ KULLANICININ TÜM REZERVASYONLARINI GETİR
    // Bu metod, giriş yapan kullanıcının tüm geçmişini listeler
    public List<Booking> getBookingsByUser(User user) {
        return bookingRepository.findByUserId(user.getId());
    }

    // ✅ REZERVASYON DETAYI GETİR (Opsiyonel: Bilet ID'sine göre)
    public Booking getBookingById(UUID bookingId) {
        return bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Rezervasyon bulunamadı!"));
    }
    // BookingService.java
    public Booking cancelBooking(UUID bookingId, User user) {
        // 1. Rezervasyonu bul
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Rezervasyon bulunamadı!"));

        // 2. Güvenlik Kontrolü: Bu bilet gerçekten giriş yapan kullanıcıya mı ait?
        if (!booking.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Bu bilet size ait değil, iptal edemezsiniz!");
        }

        // 3. Durumu güncelle
        booking.setStatus("CANCELLED");

        return bookingRepository.save(booking);
    }
    public List<Booking>
    getAllBookings() {

        return bookingRepository
                .findAll();
    }
}