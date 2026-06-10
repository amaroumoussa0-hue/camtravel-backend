package com.camtravel.repository;

import com.camtravel.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query; // 👈 Bu eksik olabilir
import java.math.BigDecimal; // 👈 Bu eksik olabilir
import java.util.UUID;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, UUID> {

    // Kullanıcının kendi biletlerini listelemek için (Zaten sendeki kod)
    List<Booking> findByUserId(UUID userId);

    // ✅ Dashboard için toplam kazancı hesaplayan sorgu
    // Süslü parantezin İÇİNDE olduğundan emin ol!
    @Query("SELECT SUM(b.tour.price) FROM Booking b WHERE b.status = 'CONFIRMED'")
    BigDecimal calculateTotalRevenue();
// =========================
// RECENT BOOKINGS
// =========================

    List<Booking>
    findTop5ByOrderByBookingDateDesc();
}
