package com.produtos.www;

import java.util.Scanner;

public class Tablet extends Produtos{

    private String modelo;

    public Tablet(String nome, double preco, String cor, String modelo) {
        super(nome, preco, cor);
        this.modelo = modelo;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    @Override
    public String toString() {
        StringBuilder s = new StringBuilder();
        s.append(super.toString());
        s.append("Modelo: "+getModelo()+"\n");
        s.append("--------------------------");
        return s.toString();
    }
}
