package com.travelease.model;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
@Entity
public class Booking {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) private AppUser user;
 @ManyToOne(optional=false) private TravelPackage travelPackage;
 private LocalDate departureDate; private LocalDate returnDate;
 private int adults; private int children;
 @Column(precision=12,scale=2) private BigDecimal totalAmount;
 @Enumerated(EnumType.STRING) private BookingStatus status=BookingStatus.PENDING;
 @Enumerated(EnumType.STRING) private PaymentStatus paymentStatus=PaymentStatus.PENDING;
 private String bookingSource="ONLINE"; private String specialRequests;
 private LocalDateTime createdAt=LocalDateTime.now();
 public Long getId(){return id;} public AppUser getUser(){return user;} public void setUser(AppUser v){user=v;}
 public TravelPackage getTravelPackage(){return travelPackage;} public void setTravelPackage(TravelPackage v){travelPackage=v;}
 public LocalDate getDepartureDate(){return departureDate;} public void setDepartureDate(LocalDate v){departureDate=v;}
 public LocalDate getReturnDate(){return returnDate;} public void setReturnDate(LocalDate v){returnDate=v;}
 public int getAdults(){return adults;} public void setAdults(int v){adults=v;}
 public int getChildren(){return children;} public void setChildren(int v){children=v;}
 public BigDecimal getTotalAmount(){return totalAmount;} public void setTotalAmount(BigDecimal v){totalAmount=v;}
 public BookingStatus getStatus(){return status;} public void setStatus(BookingStatus v){status=v;}
 public PaymentStatus getPaymentStatus(){return paymentStatus;} public void setPaymentStatus(PaymentStatus v){paymentStatus=v;}
 public String getBookingSource(){return bookingSource;} public void setBookingSource(String v){bookingSource=v;}
 public String getSpecialRequests(){return specialRequests;} public void setSpecialRequests(String v){specialRequests=v;}
 public LocalDateTime getCreatedAt(){return createdAt;}
}
