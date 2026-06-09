/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ernakh.security.user;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuarios")
@PreAuthorize("hasRole('ADMIN')")
public class UsuarioController {

    private final UserRepository userRepo;
    private final PasswordEncoder encoder;

    public UsuarioController(UserRepository userRepo, PasswordEncoder encoder) {
        this.userRepo = userRepo;
        this.encoder = encoder;
    }

    @PostMapping
    public ResponseEntity<?> cadastrar(@RequestBody AppUser usuario) {
        if (usuario.getUsername() == null || usuario.getUsername().isBlank()) {
            return ResponseEntity.badRequest().body("Username é obrigatório");
        }

        if (usuario.getPassword() == null || usuario.getPassword().isBlank()) {
            return ResponseEntity.badRequest().body("Senha é obrigatória");
        }

        if (usuario.getRole() == null) {
            return ResponseEntity.badRequest().body("Perfil é obrigatório");
        }

        if (userRepo.existsByUsername(usuario.getUsername())) {
            return ResponseEntity.badRequest().body("Username já existe");
        }

        usuario.setPassword(encoder.encode(usuario.getPassword()));
        usuario.setAtivo(true);

        return ResponseEntity.ok(userRepo.save(usuario));
    }

    @GetMapping
    public ResponseEntity<?> listar() {
        return ResponseEntity.ok(userRepo.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable Long id) {
        return userRepo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> editar(@PathVariable Long id, @RequestBody AppUser dados) {
        return userRepo.findById(id)
                .map(usuario -> {
                    usuario.setUsername(dados.getUsername());

                    if (dados.getPassword() != null && !dados.getPassword().isBlank()) {
                        usuario.setPassword(encoder.encode(dados.getPassword()));
                    }

                    usuario.setRole(dados.getRole());
                    usuario.setAtivo(dados.isAtivo());

                    return ResponseEntity.ok(userRepo.save(usuario));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> desativar(@PathVariable Long id) {
        return userRepo.findById(id)
                .map(usuario -> {
                    usuario.setAtivo(false);
                    userRepo.save(usuario);
                    return ResponseEntity.ok("Usuário desativado com sucesso");
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
