package com.travelease.controller;
import com.travelease.model.*;import com.travelease.repository.*;import org.springframework.web.bind.annotation.*;import java.util.*;
@RestController @RequestMapping("/api/admin")
public class AdminController {
 private final BookingRepository bookings;private final UserRepository users;private final DestinationRepository destinations;private final TravelPackageRepository packages;
 public AdminController(BookingRepository b,UserRepository u,DestinationRepository d,TravelPackageRepository p){bookings=b;users=u;destinations=d;packages=p;}
 @GetMapping("/dashboard") public Map<String,Object> dashboard(){return Map.of("users",users.count(),"bookings",bookings.count(),"packages",packages.count(),"destinations",destinations.count());}
 @GetMapping("/bookings") public List<Booking> bookings(){return bookings.findAll();}
 @PutMapping("/bookings/{id}/status") public Booking status(@PathVariable Long id,@RequestParam BookingStatus value){Booking b=bookings.findById(id).orElseThrow();b.setStatus(value);return bookings.save(b);}
 @PostMapping("/destinations") public Destination addDestination(@RequestBody Destination d){return destinations.save(d);}
 @PostMapping("/packages") public TravelPackage addPackage(@RequestBody Map<String,Object> m){
  TravelPackage p=new TravelPackage();p.setTitle((String)m.get("title"));p.setCategory((String)m.get("category"));p.setDays(Integer.parseInt(m.get("days").toString()));p.setNights(Integer.parseInt(m.get("nights").toString()));p.setPrice(new java.math.BigDecimal(m.get("price").toString()));p.setAvailableSeats(Integer.parseInt(m.get("availableSeats").toString()));p.setDescription((String)m.get("description"));p.setImageUrl((String)m.get("imageUrl"));p.setDestination(destinations.findById(Long.valueOf(m.get("destinationId").toString())).orElseThrow());return packages.save(p);
 }
}
