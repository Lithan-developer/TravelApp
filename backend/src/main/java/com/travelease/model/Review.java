package com.travelease.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity
public class Review {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) private AppUser user;
 @ManyToOne(optional=false) private Destination destination;
 private int rating;
 @Column(length=2000) private String comment;
 private boolean approved=false;
 private LocalDateTime createdAt=LocalDateTime.now();
 public Long getId(){return id;} public AppUser getUser(){return user;} public void setUser(AppUser v){user=v;}
 public Destination getDestination(){return destination;} public void setDestination(Destination v){destination=v;}
 public int getRating(){return rating;} public void setRating(int v){rating=v;}
 public String getComment(){return comment;} public void setComment(String v){comment=v;}
 public boolean isApproved(){return approved;} public void setApproved(boolean v){approved=v;}
 public LocalDateTime getCreatedAt(){return createdAt;}
}
