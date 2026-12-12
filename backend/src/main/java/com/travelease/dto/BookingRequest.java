package com.travelease.dto;
import jakarta.validation.constraints.*;import java.time.LocalDate;
public record BookingRequest(@NotNull Long packageId,@NotNull LocalDate departureDate,@NotNull LocalDate returnDate,@Min(1) int adults,int children,String specialRequests){}
