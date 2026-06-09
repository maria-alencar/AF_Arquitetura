/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.ernakh.security.auth;

import com.ernakh.security.security.JwtService;
import com.ernakh.security.user.*;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthenticationManager authManager;
    private final JwtService jwtService;
    private final UserRepository userRepo;
    private final PasswordEncoder encoder;

    public AuthController(
            AuthenticationManager authManager,
            JwtService jwtService,
            UserRepository userRepo,
            PasswordEncoder encoder
    ) {
        this.authManager = authManager;
        this.jwtService = jwtService;
        this.userRepo = userRepo;
        this.encoder = encoder;
    }

    @PostMapping("/login")
    public ResponseEntity<TokenResponse> login(@RequestBody LoginRequest req) {
        var tokenAuth = new UsernamePasswordAuthenticationToken(
                req.username(),
                req.password()
        );

        authManager.authenticate(tokenAuth);

        String token = jwtService.generateToken(req.username());

        var user = userRepo.findByUsername(req.username())
                .orElseThrow();

        return ResponseEntity.ok(new TokenResponse(
                token,
                "Bearer",
                user.getUsername(),
                user.getRole()
        ));
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest req) {

        if (req.username() == null || req.username().isBlank()) {
            return ResponseEntity.badRequest().body("Username é obrigatório");
        }

        if (req.password() == null || req.password().isBlank()) {
            return ResponseEntity.badRequest().body("Senha é obrigatória");
        }

        if (req.role() == null) {
            return ResponseEntity.badRequest().body("Perfil é obrigatório");
        }

        if (userRepo.existsByUsername(req.username())) {
            return ResponseEntity.badRequest().body("Username já existe");
        }

        var user = new AppUser(
                req.username(),
                encoder.encode(req.password()),
                req.role()
        );

        userRepo.save(user);

        return ResponseEntity.ok("Usuário criado com role " + req.role());
    }
}