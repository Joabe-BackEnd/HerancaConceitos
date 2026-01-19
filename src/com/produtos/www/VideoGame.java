package com.produtos.www;

import java.util.Scanner;

public class VideoGame extends Produtos{

    private String modelo;
    private boolean bloqueado;

    public VideoGame(String nome, double preco, String cor, String modelo, boolean bloqueado) {
        super(nome, preco, cor);
        this.modelo = modelo;
        this.bloqueado = bloqueado;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public boolean isBloqueado() {
        return bloqueado;
    }

    public void setBloqueado(boolean bloqueado) {
        this.bloqueado = bloqueado;
    }

    @Override
    public String toString() {
        StringBuilder s = new StringBuilder();
        s.append(super.toString());
        s.append("Modelo: "+ getModelo()+"\n");
        if (isBloqueado()){
            s.append("Bloqueado? Sim\n");
        }else {
            s.append("Bloqueado? Não\n");
        }
        s.append("--------------------------");
        return s.toString();
    }
}
