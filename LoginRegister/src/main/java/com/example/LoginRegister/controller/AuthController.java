package com.example.LoginRegister.controller;

import com.example.LoginRegister.model.User;
import com.example.LoginRegister.model.Role;
import com.example.LoginRegister.repository.UserRepository;
import com.example.LoginRegister.security.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/auth")
public class AuthController {
	public record AuthRequest(String username, String password) {}
	public record AuthResponse(String token) {}
	
	private final AuthenticationManager authManager;
    private final UserRepository userRepo;
    private final PasswordEncoder encoder;
    private final JwtUtil jwtUtil;

    public AuthController(AuthenticationManager authManager, UserRepository userRepo,
                          PasswordEncoder encoder, JwtUtil jwtUtil){
        this.authManager = authManager;
        this.userRepo = userRepo;
        this.encoder = encoder;
        this.jwtUtil = jwtUtil;
    }
    
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody AuthRequest req){
        if(userRepo.findByUsername(req.username()).isPresent()) {
            return ResponseEntity.badRequest().body("Username taken");
        }
        User u = new User(req.username(), encoder.encode(req.password()), Role.ROLE_USER);
        userRepo.save(u);
        return ResponseEntity.ok("Registered");
    }
    
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest req){
        try {
            authManager.authenticate(new UsernamePasswordAuthenticationToken(req.username(), req.password()));
            String token = jwtUtil.generateToken(req.username());
            return ResponseEntity.ok(new AuthResponse(token));
        } catch (BadCredentialsException ex) {
            return ResponseEntity.status(401).body("Invalid credentials");
        }
    }
	
}
