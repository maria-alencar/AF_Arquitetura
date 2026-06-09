/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ernakh.security.categoria;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {

    private final CategoriaRepository categoriaRepo;

    public CategoriaController(CategoriaRepository categoriaRepo) {
        this.categoriaRepo = categoriaRepo;
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> cadastrar(@RequestBody Categoria categoria) {
        if (categoria.getNome() == null || categoria.getNome().isBlank()) {
            return ResponseEntity.badRequest().body("Nome da categoria é obrigatório");
        }

        Categoria salva = categoriaRepo.save(categoria);
        return ResponseEntity.ok(salva);
    }

    @GetMapping
    public ResponseEntity<?> listar() {
        return ResponseEntity.ok(categoriaRepo.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable Long id) {
        return categoriaRepo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> editar(@PathVariable Long id, @RequestBody Categoria dados) {
        return categoriaRepo.findById(id)
                .map(categoria -> {
                    categoria.setNome(dados.getNome());
                    categoria.setDescricao(dados.getDescricao());
                    categoria.setAtivo(dados.isAtivo());

                    Categoria atualizada = categoriaRepo.save(categoria);
                    return ResponseEntity.ok(atualizada);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> excluir(@PathVariable Long id) {
        return categoriaRepo.findById(id)
                .map(categoria -> {
                    categoria.setAtivo(false);
                    categoriaRepo.save(categoria);
                    return ResponseEntity.ok("Categoria desativada com sucesso");
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
