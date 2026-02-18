package com.api.usuarios.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "tb_funcionario")
public class Funcionario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String email;

    private boolean possuiNotebook = false;

    public Funcionario(){

    }

    public Funcionario(String nome, String email){
        this.nome = nome;
        this.email = email;
        this.possuiNotebook = possuiNotebook;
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

    public boolean isPossuiNotebook() {
        return possuiNotebook;
    }

    public void setPossuiNotebook(boolean possuiNotebook) {
        this.possuiNotebook = possuiNotebook;
    }
}