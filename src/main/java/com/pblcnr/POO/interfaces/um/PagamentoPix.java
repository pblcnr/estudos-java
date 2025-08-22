package com.pblcnr.POO.interfaces.um;

public class PagamentoPix implements Pagavel{
    private String chavePix;
    private String nomeTitular;

    public PagamentoPix(String chavePix, String nomeTitular) {
        this.chavePix = chavePix;
        this.nomeTitular = nomeTitular;
    }

    @Override
    public boolean processarPagamento(double valor) {
        if (valor <= 0 || valor > 5000 || !validarDados()) {
            return false;
        }

        System.out.println("Pix de R$ " + valor + " enviado para " + chavePix);
        return true;
    }

    @Override
    public boolean validarDados() {
        boolean isEmail = chavePix.contains("@");
        boolean isTelefone = chavePix.length() == 11;
        boolean isCNPJ = chavePix.length() == 14;

        if (!isEmail && !isTelefone && !isCNPJ) {
            return false;
        }

        if (nomeTitular.trim().isEmpty()) {
            return false;
        }

        return true;
    }

    @Override
    public String obterTipoPagamento() {
        return "PIX";
    }

    public String getChavePix() {
        return chavePix;
    }

    public void setChavePix(String chavePix) {
        this.chavePix = chavePix;
    }

    public String getNomeTitular() {
        return nomeTitular;
    }

    public void setNomeTitular(String nomeTitular) {
        this.nomeTitular = nomeTitular;
    }
}
