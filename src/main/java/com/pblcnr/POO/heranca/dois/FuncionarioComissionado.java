package com.pblcnr.POO.heranca.dois;

public class FuncionarioComissionado extends Funcionario {
    private int vendas;
    private double percentualComissao;

    public FuncionarioComissionado(String nome, double salarioBase, String departamento, int vendas, double percentualComissao) {
        super(nome, salarioBase, departamento);
        this.vendas = vendas;
        this.percentualComissao = percentualComissao;
    }

    @Override
    public double calcularSalario() {
        return salarioBase + (vendas * percentualComissao / 100);
    }

    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.println("Vendas: " + vendas);
        System.out.println("Comissão: " + percentualComissao + "%");
    }

    public void adicionarVenda(double valor) {
        System.out.println("Valor da venda: R$ " + valor);
        vendas++;
    }

    public double getPercentualComissao() {
        return percentualComissao;
    }

    public void setPercentualComissao(double percentualComissao) {
        if (percentualComissao >= 0 && percentualComissao <= 100) {
            this.percentualComissao = percentualComissao;
        }
    }

    public int getVendas() {
        return vendas;
    }

    public void setVendas(int vendas) {
        if (vendas >= 0) {
            this.vendas = vendas;
        }
    }
}
