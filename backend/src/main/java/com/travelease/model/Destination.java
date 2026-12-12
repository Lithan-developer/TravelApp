package com.travelease.model;
import jakarta.persistence.*;
@Entity
public class Destination {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String name;
 private String country;
 @Column(length=2000) private String description;
 private String imageUrl;
 private String bestTime;
 public Long getId(){return id;} public String getName(){return name;} public void setName(String v){name=v;}
 public String getCountry(){return country;} public void setCountry(String v){country=v;}
 public String getDescription(){return description;} public void setDescription(String v){description=v;}
 public String getImageUrl(){return imageUrl;} public void setImageUrl(String v){imageUrl=v;}
 public String getBestTime(){return bestTime;} public void setBestTime(String v){bestTime=v;}
}
