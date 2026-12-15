package com.example.dao_implement;

public class Cliente {
    private String nome , telefone;

    public Cliente(String nome , String telefone) {
        this.nome = nome;
        this.telefone = telefone;
    }

    public Cliente(){}

    public String getNome() {
        return nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
