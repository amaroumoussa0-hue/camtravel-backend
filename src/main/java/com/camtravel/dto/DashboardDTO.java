package com.camtravel.dto;

import java.math.BigDecimal;

public class DashboardDTO {
    private long totalUsers;
    private long totalBookings;
    private BigDecimal totalRevenue;
    private long totalTours;

    // Constructor (Zaten yapmıştık)
    public DashboardDTO(long totalUsers, long totalBookings, BigDecimal totalRevenue, long totalTours) {
        this.totalUsers = totalUsers;
        this.totalBookings = totalBookings;
        this.totalRevenue = totalRevenue;
        this.totalTours = totalTours;
    }

    // ✅ BU METOTLAR ŞART (Spring'in JSON üretmesi için):
    public long getTotalUsers() { return totalUsers; }
    public long getTotalBookings() { return totalBookings; }
    public BigDecimal getTotalRevenue() { return totalRevenue; }
    public long getTotalTours() { return totalTours; }

    // İsteğe bağlı Setterlar:
    public void setTotalUsers(long totalUsers) { this.totalUsers = totalUsers; }
    public void setTotalBookings(long totalBookings) { this.totalBookings = totalBookings; }
    public void setTotalRevenue(BigDecimal totalRevenue) { this.totalRevenue = totalRevenue; }
    public void setTotalTours(long totalTours) { this.totalTours = totalTours; }
}