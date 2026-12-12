package com.travelease.model;
import jakarta.persistence.*;
import java.math.BigDecimal;
@Entity @Table(name="travel_packages")
public class TravelPackage {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String title;
 private String category;
 @ManyToOne(optional=false) private Destination destination;
 private int days; private int nights;
 @Column(precision=12,scale=2) private BigDecimal price;
 private int availableSeats;
 private String imageUrl;
 @Column(length=4000) private String description;
 @Column(length=6000) private String itinerary;
 private boolean active=true;
 public Long getId(){return id;} public String getTitle(){return title;} public void setTitle(String v){title=v;}
 public String getCategory(){return category;} public void setCategory(String v){category=v;}
 public Destination getDestination(){return destination;} public void setDestination(Destination v){destination=v;}
 public int getDays(){return days;} public void setDays(int v){days=v;}
 public int getNights(){return nights;} public void setNights(int v){nights=v;}
 public BigDecimal getPrice(){return price;} public void setPrice(BigDecimal v){price=v;}
 public int getAvailableSeats(){return availableSeats;} public void setAvailableSeats(int v){availableSeats=v;}
 public String getImageUrl(){return imageUrl;} public void setImageUrl(String v){imageUrl=v;}
 public String getDescription(){return description;} public void setDescription(String v){description=v;}
 public String getItinerary(){return itinerary;} public void setItinerary(String v){itinerary=v;}
 public boolean isActive(){return active;} public void setActive(boolean v){active=v;}
}
