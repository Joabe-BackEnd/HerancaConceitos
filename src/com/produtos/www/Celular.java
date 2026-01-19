package com.produtos.www;

import java.util.Scanner;

public class Celular extends Produtos{

    private String processador;
    private int memoria;

    public Celular(String nome, double preco,String cor, int memoria, String processador) {
        super(nome, preco, cor);
        this.memoria = memoria;
        this.processador = processador;
    }

    public int getMemoria() {
        return memoria;
    }

    public void setMemoria(int memoria) {
        this.memoria = memoria;
    }

    public String getProcessador() {
        return processador;
    }

    public void setProcessador(String processador) {
        this.processador = processador;
    }

    @Override
    public String toString() {
        StringBuilder s = new StringBuilder();
        s.append(super.toString());
        s.append("Processador: "+getProcessador()+"\n");
        s.append("Memória: "+getMemoria()+"GB\n");
        s.append("--------------------------");
        return s.toString();
    }
}
