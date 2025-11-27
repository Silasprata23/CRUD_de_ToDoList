package org.example.todolist.dto;

import jakarta.validation.constraints.NotBlank;
import org.example.todolist.entities.Status;

import java.time.LocalDate;

public class TarefaDTO {

    private long id;
    @NotBlank
    private String nome;
    @NotBlank
    private String descricao;
    private Status status;
    private LocalDate dtinicio;
    private LocalDate dtFim;

    public TarefaDTO(String nome, String descricao, Status status, LocalDate dtinicio, LocalDate dtFim) {
        this.nome = nome;
        this.descricao = descricao;
        this.status = status;
        this.dtinicio = dtinicio;
        this.dtFim = dtFim;
    }

    public TarefaDTO(long id, String nome, String descricao, Status status, LocalDate dtinicio, LocalDate dtFim) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.status = status;
        this.dtinicio = dtinicio;
        this.dtFim = dtFim;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public LocalDate getDtinicio() {
        return dtinicio;
    }

    public void setDtinicio(LocalDate dtinicio) {
        this.dtinicio = dtinicio;
    }

    public LocalDate getDtFim() {
        return dtFim;
    }

    public void setDtFim(LocalDate dtFim) {
        this.dtFim = dtFim;
    }
}
