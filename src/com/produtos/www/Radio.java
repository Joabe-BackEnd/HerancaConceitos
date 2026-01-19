package com.produtos.www;

import java.util.Scanner;

public class Radio extends Produtos{

    private int frequencia;

    public Radio(String nome, double preco,String cor, int frequencia) {
        super(nome, preco, cor);
        this.frequencia = frequencia;
    }

    public int getFrequencia() {
        return frequencia;
    }

    public void setFrequencia(int frequencia) {
        this.frequencia = frequencia;
    }

    @Override
    public String toString() {
        StringBuilder s = new StringBuilder();
        s.append(super.toString());
        s.append("Frequência: " +getFrequencia() + "heartz\n");
        s.append("--------------------------");
        return s.toString();
    }
}
