package com.pblcnr.POO.enumeracao.tres;

public final class ContaSimples extends ContaBancaria {

    public ContaSimples(String numero, String titular, TipoConta tipo) {
        super(numero, titular, tipo);
        if (tipo != TipoConta.CORRENTE && tipo != TipoConta.POUPANCA) {
            System.out.println("Erro.");
        }
    }

    @Override
    public void sacar(double valor) {
        if (status != StatusConta.ATIVA) {
            System.out.println("A conta precisa estar ativa.");
        } else if (valor <= 0) {
            System.out.println("Valor precisa ser positivo.");
        } else if (tipo == TipoConta.CORRENTE) {
            double limiteDisponivel = saldo + tipo.getLimiteCredito();
            if (valor <= limiteDisponivel) {
                saldo -= valor;
            } else {
                System.out.println("Saldo insuficiente");
            }
        } else if (tipo == TipoConta.POUPANCA) {
            if (valor <= saldo) {
                saldo -= valor;
            } else {
                System.out.println("Saldo insuficiente");
            }
        }
    }

    public final void cobrarTarifa() {
        saldo -= tipo.getTarifaMensal();
    }
}
