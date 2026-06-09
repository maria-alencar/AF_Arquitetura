/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ernakh.security.user;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository repo;
    private final PasswordEncoder encoder;

    public DataInitializer(UserRepository repo, PasswordEncoder encoder) {
        this.repo = repo;
        this.encoder = encoder;
    }

    @Override
    public void run(String... args) {
        if (!repo.existsByUsername("admin")) {
            repo.save(new AppUser("admin", encoder.encode("admin123"), Role.ADMIN));
        }

        if (!repo.existsByUsername("tecnico")) {
            repo.save(new AppUser("tecnico", encoder.encode("tecnico123"), Role.TECNICO));
        }

        if (!repo.existsByUsername("cliente")) {
            repo.save(new AppUser("cliente", encoder.encode("cliente123"), Role.CLIENTE));
        }
    }
}