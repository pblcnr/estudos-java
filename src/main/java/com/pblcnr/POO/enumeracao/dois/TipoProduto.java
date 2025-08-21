package com.pblcnr.POO.enumeracao.dois;

public enum TipoProduto {
    ELETRONICO(0.10), ROUPA(0.05), LIVRO(0.02), CASA(0.15);

    private final double taxaDesconto;

    TipoProduto(double taxaDesconto) {
        this.taxaDesconto = taxaDesconto;
    }

    public double getTaxaDesconto() {
        return taxaDesconto;
    }
}
