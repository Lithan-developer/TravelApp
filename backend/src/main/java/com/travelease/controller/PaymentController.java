package com.travelease.controller;
import org.springframework.web.bind.annotation.*;import java.util.Map;
@RestController @RequestMapping("/api/payments")
public class PaymentController {
 @PostMapping("/intent") public Map<String,Object> intent(@RequestBody Map<String,Object> body){
  // Development placeholder only. Replace with Razorpay order creation on the server.
  return Map.of("status","PENDING","message","Payment gateway is not configured. Do not treat a QR scan or screenshot as verified payment.","bookingId",body.getOrDefault("bookingId",""));
 }
}
