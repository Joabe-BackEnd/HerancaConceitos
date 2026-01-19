package com.produtos.www;

import java.util.Scanner;

public class Televisao extends Produtos{

    private int polegadas;
    private boolean smart;

    public Televisao(String nome, double preco, String cor, int polegadas, boolean smart) {
        super(nome, preco, cor);
        this.polegadas = polegadas;
        this.smart = smart;
    }

    public int getPolegadas() {
        return polegadas;
    }

    public void setPolegadas(int polegadas) {
        this.polegadas = polegadas;
    }

    public boolean isSmart() {
        return smart;
    }

    public void setSmart(boolean smart) {
        this.smart = smart;
    }

    @Override
    public String toString() {
        StringBuilder s = new StringBuilder();
        s.append(super.toString());
        s.append("Polegadas: "+ getPolegadas()+"\n");
        if (isSmart()){
            s.append("Smart? Sim\n");
        }else {
            s.append("Smart? Não\n");
        }
        s.append("--------------------------");
        return s.toString();
    }
}
