package com.pblcnr.POO.enumeracao.dois;

public final class Produto {
    private final String codigo;
    private String nome;
    private TipoProduto tipo;
    private double preco;

    public Produto(String codigo, String nome, TipoProduto tipo, double preco) {
        this.codigo = codigo;
        this.nome = nome;
        this.tipo = tipo;
        this.preco = preco;
    }

    public final double calcularDesconto() {
        return preco * tipo.getTaxaDesconto();
    }

    public double calcularPrecoFinal() {
       return preco - calcularDesconto();
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public TipoProduto getTipo() {
        return tipo;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public void setTipo(TipoProduto tipo) {
        this.tipo = tipo;
    }
}
