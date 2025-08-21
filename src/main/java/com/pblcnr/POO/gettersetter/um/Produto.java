package com.pblcnr.POO.gettersetter.um;

public class Produto {
    private String nome;
    private double preco;
    private int quantidade;

    public void exibirInfo() {
        System.out.println("Nome do produto: " + nome);
        System.out.println("Preço do produto: " + preco);
        System.out.println("Quantidade do produto: " + quantidade);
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
        if (preco < 0) {
            System.out.println("O preço não pode ser negativo.");
        } else {
            this.preco = preco;
        }
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        if (quantidade <= 0) {
            System.out.println("Quantidade não pode ser nula.");
        } else {
            this.quantidade = quantidade;
        }
    }
}
