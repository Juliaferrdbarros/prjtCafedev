package com.julia.br.dto;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;

public class ClienteRequestDTO {

    @NotNull
    private String nome;

    @Email
    @NotNull
    private String email;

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
}