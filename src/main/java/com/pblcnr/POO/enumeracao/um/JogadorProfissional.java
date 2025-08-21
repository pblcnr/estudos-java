package com.pblcnr.POO.enumeracao.um;

import java.util.ArrayList;
import java.util.List;

public class JogadorProfissional {
    private String nome;
    private final String categoria;
    private List<Jogo> jogos = new ArrayList<>();

    public JogadorProfissional(String nome, String categoria) {
        this.nome = nome;
        this.categoria = categoria;
    }

    public void adicionarJogo(Jogo jogo) {
        jogos.add(jogo);
    }

    public int calcularPontuacaoTotal() {
        int total = 0;
        for (Jogo jogo : jogos) {
            if (jogo.getStatusJogo() == StatusJogo.FINALIZADO) {
                total += jogo.getPontuacao();
            }
        }
        return total;
    }

    public void exibirHistorico() {
        for (Jogo jogo : jogos) {
            jogo.exibirStatus(true);
        }
    }

    public String getNome() {
        return nome;
    }

    public List<Jogo> getJogos() {
        return jogos;
    }

    public String getCategoria() {
        return categoria;
    }
}
