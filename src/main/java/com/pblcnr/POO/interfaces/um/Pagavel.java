package com.pblcnr.POO.interfaces.um;

public interface Pagavel {

    boolean processarPagamento(double valor);

    boolean validarDados();

    String obterTipoPagamento();
}
