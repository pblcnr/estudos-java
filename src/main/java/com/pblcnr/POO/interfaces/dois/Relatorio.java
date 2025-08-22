package com.pblcnr.POO.interfaces.dois;

public interface Relatorio {
    String gerarRelatorio();
    boolean salvarArquivo(String nomeArquivo);
    int obterTamanho();
}
