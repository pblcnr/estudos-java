package com.pblcnr.POO.interfaces.um;

public class PagamentoCartao implements Pagavel{
    private String numeroCartao;
    private String nomeTitular;
    private String dataVencimento;

    public PagamentoCartao(String numeroCartao, String nomeTitular, String dataVencimento) {
        this.numeroCartao = numeroCartao;
        this.nomeTitular = nomeTitular;
        this.dataVencimento = dataVencimento;
    }

    @Override
    public boolean processarPagamento(double valor) {
        if (valor <= 0) {
            return false;
        }

        if (!validarDados()) {
            return false;
        }

        System.out.println("Pagamento de R$ " + valor + " processado no cartão " + numeroCartao);
        return true;
    }

    @Override
    public boolean validarDados() {
        if (numeroCartao.length() != 16 || nomeTitular.trim().isEmpty()) {
            return false;
        }

        return true;
    }

    @Override
    public String obterTipoPagamento() {
        return "Cartão de Crédito";
    }

    public String getDataVencimento() {
        return dataVencimento;
    }

    public void setDataVencimento(String dataVencimento) {
        this.dataVencimento = dataVencimento;
    }

    public String getNomeTitular() {
        return nomeTitular;
    }

    public void setNomeTitular(String nomeTitular) {
        this.nomeTitular = nomeTitular;
    }

    public String getNumeroCartao() {
        return numeroCartao;
    }

    public void setNumeroCartao(String numeroCartao) {
        this.numeroCartao = numeroCartao;
    }
}
