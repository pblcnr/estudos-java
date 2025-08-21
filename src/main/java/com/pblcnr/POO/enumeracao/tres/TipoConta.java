package com.pblcnr.POO.enumeracao.tres;

public enum TipoConta {
    CORRENTE("Conta Corrente", 1000.0, 5.0),
    POUPANCA("Conta Poupança", 0.0, 0.0),
    PREMIUM("Conta Premium", 5000.0, 0.0);

    private final String descricao;
    private final double limiteCredito;
    private final double tarifaMensal;

    TipoConta(String descricao, double limiteCredito, double tarifaMensal) {
        this.descricao = descricao;
        this.limiteCredito = limiteCredito;
        this.tarifaMensal = tarifaMensal;
    }

    public String getDescricao() {
        return descricao;
    }

    public double getLimiteCredito() {
        return limiteCredito;
    }

    public double getTarifaMensal() {
        return tarifaMensal;
    }
}
