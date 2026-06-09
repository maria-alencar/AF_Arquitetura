/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ernakh.security.chamado;

import com.ernakh.security.categoria.Categoria;
import com.ernakh.security.user.AppUser;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class Chamado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titulo;

    @Column(length = 2000)
    private String descricao;

    @ManyToOne
    private Categoria categoria;

    @Enumerated(EnumType.STRING)
    private StatusChamado status = StatusChamado.ABERTO;

    @Enumerated(EnumType.STRING)
    private Prioridade prioridade;

    @ManyToOne
    private AppUser solicitante;

    @ManyToOne
    private AppUser tecnicoResponsavel;

    private LocalDateTime dataAbertura = LocalDateTime.now();

    private LocalDateTime dataAtualizacao = LocalDateTime.now();

    private String respostaTecnica;

    public Chamado() {
    }

    public Long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public StatusChamado getStatus() {
        return status;
    }

    public Prioridade getPrioridade() {
        return prioridade;
    }

    public AppUser getSolicitante() {
        return solicitante;
    }

    public AppUser getTecnicoResponsavel() {
        return tecnicoResponsavel;
    }

    public LocalDateTime getDataAbertura() {
        return dataAbertura;
    }

    public LocalDateTime getDataAtualizacao() {
        return dataAtualizacao;
    }

    public String getRespostaTecnica() {
        return respostaTecnica;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public void setStatus(StatusChamado status) {
        this.status = status;
    }

    public void setPrioridade(Prioridade prioridade) {
        this.prioridade = prioridade;
    }

    public void setSolicitante(AppUser solicitante) {
        this.solicitante = solicitante;
    }

    public void setTecnicoResponsavel(AppUser tecnicoResponsavel) {
        this.tecnicoResponsavel = tecnicoResponsavel;
    }

    public void setDataAtualizacao(LocalDateTime dataAtualizacao) {
        this.dataAtualizacao = dataAtualizacao;
    }

    public void setRespostaTecnica(String respostaTecnica) {
        this.respostaTecnica = respostaTecnica;
    }
}
