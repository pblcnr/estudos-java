package com.pblcnr.POO.enumeracao.um;

public final class Jogo {
    private final String nome;
    private StatusJogo statusJogo;
    private int pontuacao;
    private final int PONTUACAO_MAXIMA = 1000;

    public Jogo(String nome) {
        this.nome = nome;
        statusJogo = StatusJogo.PENDENTE;
        pontuacao = 0;
    }

    public final void iniciarJogo() {
        setStatusJogo(StatusJogo.EM_ANDAMENTO);
    }

    public void pausarJogo() {
        if (statusJogo == StatusJogo.EM_ANDAMENTO) {
            setStatusJogo(StatusJogo.PAUSADO);
        }
    }

    public void finalizarJogo() {
        if (statusJogo == StatusJogo.EM_ANDAMENTO || statusJogo == StatusJogo.PAUSADO) {
            setStatusJogo(StatusJogo.FINALIZADO);
        }
    }

    public void adicionarPontos(int pontos) {
        if (pontuacao + pontos > PONTUACAO_MAXIMA) {
            pontuacao = PONTUACAO_MAXIMA;
        } else {
            pontuacao += pontos;
        }
    }

    public void exibirStatus() {
        System.out.println("Nome do jogador: " + nome);
        System.out.println("Status do jog0: " + getStatusJogo());
    }

    public void exibirStatus(boolean detalhado) {
        if (detalhado) {
            exibirStatus();
            System.out.println("Pontuação: " + pontuacao);
        }
    }

    public String getNome() {
        return nome;
    }

    public int getPontuacao() {
        return pontuacao;
    }

    public int getPONTUACAO_MAXIMA() {
        return PONTUACAO_MAXIMA;
    }

    public StatusJogo getStatusJogo() {
        return statusJogo;
    }

    public void setPontuacao(int pontuacao) {
        this.pontuacao = pontuacao;
    }

    public void setStatusJogo(StatusJogo statusJogo) {
        this.statusJogo = statusJogo;
    }
}
