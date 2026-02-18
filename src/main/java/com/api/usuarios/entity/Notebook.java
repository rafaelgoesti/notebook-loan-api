package com.api.usuarios.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "tb_notebook")
public class Notebook {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String marca;
    private String modelo;
    private boolean disponivel;

    public Notebook(){

    }

    public Notebook(String marca, String modelo, Boolean disponivel){
        this.marca = marca;
        this.modelo = modelo;
        this.disponivel = disponivel;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }
}
