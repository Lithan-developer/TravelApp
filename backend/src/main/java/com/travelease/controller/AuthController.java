package com.travelease.controller;
import com.travelease.dto.*;import com.travelease.model.*;import com.travelease.repository.UserRepository;import com.travelease.security.JwtService;
import jakarta.validation.Valid;import org.springframework.http.*;import org.springframework.security.authentication.*;import org.springframework.security.crypto.password.PasswordEncoder;import org.springframework.web.bind.annotation.*;
import java.util.Map;
@RestController @RequestMapping("/api/auth")
public class AuthController {
 private final UserRepository users;private final PasswordEncoder encoder;private final AuthenticationManager auth;private final JwtService jwt;
 public AuthController(UserRepository u,PasswordEncoder e,AuthenticationManager a,JwtService j){users=u;encoder=e;auth=a;jwt=j;}
 @PostMapping("/register") public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest r){
  if(users.findByEmail(r.email()).isPresent())return ResponseEntity.badRequest().body(Map.of("message","Email already registered"));
  AppUser u=new AppUser();u.setName(r.name());u.setEmail(r.email());u.setPassword(encoder.encode(r.password()));u.setPhone(r.phone());u.setRole(Role.USER);users.save(u);
  return ResponseEntity.ok(Map.of("token",jwt.generate(u.getEmail(),"USER"),"role","USER","name",u.getName(),"email",u.getEmail()));
 }
 @PostMapping("/login") public ResponseEntity<?> login(@Valid @RequestBody AuthRequest r){
  auth.authenticate(new UsernamePasswordAuthenticationToken(r.email(),r.password()));AppUser u=users.findByEmail(r.email()).orElseThrow();
  return ResponseEntity.ok(Map.of("token",jwt.generate(u.getEmail(),u.getRole().name()),"role",u.getRole().name(),"name",u.getName(),"email",u.getEmail()));
 }
}
