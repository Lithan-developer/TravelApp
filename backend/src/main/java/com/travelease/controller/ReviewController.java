package com.travelease.controller;
import com.travelease.model.*;import com.travelease.repository.*;import org.springframework.security.core.Authentication;import org.springframework.web.bind.annotation.*;import java.util.*;
@RestController @RequestMapping("/api/reviews")
public class ReviewController {
 private final ReviewRepository reviews;private final UserRepository users;private final DestinationRepository destinations;
 public ReviewController(ReviewRepository r,UserRepository u,DestinationRepository d){reviews=r;users=u;destinations=d;}
 @GetMapping("/public") public List<Review> publicReviews(){return reviews.findByApprovedTrueOrderByCreatedAtDesc();}
 @PostMapping public Review create(@RequestBody Map<String,Object> m,Authentication a){Review r=new Review();r.setUser(users.findByEmail(a.getName()).orElseThrow());r.setDestination(destinations.findById(Long.valueOf(m.get("destinationId").toString())).orElseThrow());r.setRating(Integer.parseInt(m.get("rating").toString()));r.setComment((String)m.get("comment"));return reviews.save(r);}
}
