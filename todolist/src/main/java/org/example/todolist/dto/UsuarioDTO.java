package org.example.todolist.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.example.todolist.entities.Usuario;

public class UsuarioDTO {

    private long id;
    @NotBlank(message = "Digite um nome valido ")
    private String nome;
    @NotBlank(message = "Digite um email valido ")
    private String email;
    @Size(min = 6, max = 20,message = "A senha deve ter entre 2 a 20 caracteres")
    private String senha;

    public UsuarioDTO(Usuario user) {
        this.email = user.getEmail();
        this.nome = user.getNome();
    }

    public UsuarioDTO(long id, String nome, String email, String senha) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.senha = senha;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }
}
