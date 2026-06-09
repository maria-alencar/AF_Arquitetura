/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ernakh.security.chamado;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/chamados")
public class ChamadoController {

    private final ChamadoRepository chamadoRepo;

    public ChamadoController(ChamadoRepository chamadoRepo) {
        this.chamadoRepo = chamadoRepo;
    }

    @PostMapping
    public ResponseEntity<?> criar(@RequestBody Chamado chamado) {

        chamado.setStatus(StatusChamado.ABERTO);

        Chamado salvo = chamadoRepo.save(chamado);

        return ResponseEntity.ok(salvo);
    }

    @GetMapping
    public List<Chamado> listarTodos() {
        return chamadoRepo.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscar(@PathVariable Long id) {

        return chamadoRepo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> atualizar(
            @PathVariable Long id,
            @RequestBody Chamado dados
    ) {

        return chamadoRepo.findById(id)
                .map(chamado -> {

                    chamado.setTitulo(dados.getTitulo());
                    chamado.setDescricao(dados.getDescricao());
                    chamado.setCategoria(dados.getCategoria());
                    chamado.setPrioridade(dados.getPrioridade());
                    chamado.setTecnicoResponsavel(dados.getTecnicoResponsavel());
                    chamado.setRespostaTecnica(dados.getRespostaTecnica());
                    chamado.setStatus(dados.getStatus());

                    return ResponseEntity.ok(chamadoRepo.save(chamado));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<?> alterarStatus(
            @PathVariable Long id,
            @RequestParam StatusChamado status
    ) {

        return chamadoRepo.findById(id)
                .map(chamado -> {

                    chamado.setStatus(status);

                    return ResponseEntity.ok(chamadoRepo.save(chamado));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> excluir(@PathVariable Long id) {

        if (!chamadoRepo.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        chamadoRepo.deleteById(id);

        return ResponseEntity.ok("Chamado excluído com sucesso");
    }
}