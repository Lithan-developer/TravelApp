package com.travelease.controller;
import com.travelease.dto.BookingRequest;import com.travelease.model.*;import com.travelease.repository.*;
import jakarta.validation.Valid;import org.springframework.security.core.Authentication;import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;import java.util.List;
@RestController @RequestMapping("/api/bookings")
public class BookingController {
 private final BookingRepository bookings;private final UserRepository users;private final TravelPackageRepository packages;
 public BookingController(BookingRepository b,UserRepository u,TravelPackageRepository p){bookings=b;users=u;packages=p;}
 @PostMapping public Booking create(@Valid @RequestBody BookingRequest r,Authentication a){
  AppUser u=users.findByEmail(a.getName()).orElseThrow();TravelPackage p=packages.findById(r.packageId()).orElseThrow();
  int count=r.adults()+r.children();if(count<1||count>p.getAvailableSeats())throw new IllegalArgumentException("Not enough available seats");
  if(r.returnDate().isBefore(r.departureDate()))throw new IllegalArgumentException("Return date must be after departure date");
  Booking b=new Booking();b.setUser(u);b.setTravelPackage(p);b.setDepartureDate(r.departureDate());b.setReturnDate(r.returnDate());b.setAdults(r.adults());b.setChildren(r.children());b.setSpecialRequests(r.specialRequests());
  b.setTotalAmount(p.getPrice().multiply(BigDecimal.valueOf(count)));return bookings.save(b);
 }
 @GetMapping("/mine") public List<Booking> mine(Authentication a){return bookings.findByUserEmailOrderByCreatedAtDesc(a.getName());}
}
