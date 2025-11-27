package org.example.todolist.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import org.example.todolist.dto.TarefaDTO;

import java.time.LocalDate;

@Entity
public class Tarefa {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;
    private String nome;
    private String descricao;
    private Status status;
    private LocalDate dtinicio;
    private LocalDate dtFim;

    public Tarefa() {
    }

    public Tarefa(TarefaDTO dto) {
        this.nome = dto.getNome();
        this.descricao = dto.getDescricao();
        this.status = Status.PENDETE;
        this.dtinicio = LocalDate.now();
    }

    public Tarefa(String nome, String descricao, Status status) {
        this.nome = nome;
        this.descricao = descricao;
        this.status = status;
    }

    public Tarefa(LocalDate dtFim, LocalDate dtinicio, Status status, String descricao, String nome) {
        this.dtFim = dtFim;
        this.dtinicio = dtinicio;
        this.status = status;
        this.descricao = descricao;
        this.nome = nome;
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
