package com.produtos.www;

import java.util.Scanner;

public abstract class Produtos {

    private String nome;
    private double preco;
    private String cor;

    public Produtos(String nome, double preco, String cor) {
        this.nome = nome;
        this.preco = preco;
        this.cor = cor;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public void adicionarProdutos(Produtos p){

    }

    public void listaDeProdutos(){

    }

    public String getCor() {
        return cor;
    }

    @Override
    public String toString() {
        StringBuilder s = new StringBuilder();
        s.append("--------------------------\n");
        s.append("Nome: "+ getNome() + "\n");
        s.append("Cor: "+ getCor()+ "\n");
        s.append("Preço: R$"+ getPreco() + "\n");
        return s.toString();
    }
}
