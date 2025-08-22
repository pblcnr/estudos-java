package com.pblcnr.POO.interfaces.dois;

public class RelatorioVendas implements Relatorio{
    private String periodo;
    private double totalVendas;
    private int quantidadeVendas;

    public RelatorioVendas(String periodo, double totalVendas, int quantidadeVendas) {
        this.periodo = periodo;
        this.totalVendas = totalVendas;
        this.quantidadeVendas = quantidadeVendas;
    }

    @Override
    public String gerarRelatorio() {
        return "=== RELATÓRIO DE VENDAS ===\n" +
                "Período: " + periodo + "\nTotal de Vendas: R$ "
                + totalVendas + "\nQuantidade de Vendas: " + quantidadeVendas
                + "\nMédia por Venda: R$ " + calcularMediaVenda();
    }

    @Override
    public boolean salvarArquivo(String nomeArquivo) {
        if (nomeArquivo.trim().isEmpty()) {
            return false;
        }

        System.out.println("Relatório de vendas salvo em: " + nomeArquivo + ".pdf");
        return true;
    }

    @Override
    public int obterTamanho() {
        return 4;
    }

    public double calcularMediaVenda() {
        return totalVendas / quantidadeVendas;
    }

    public String getPeriodo() {
        return periodo;
    }

    public void setPeriodo(String periodo) {
        this.periodo = periodo;
    }

    public int getQuantidadeVendas() {
        return quantidadeVendas;
    }

    public void setQuantidadeVendas(int quantidadeVendas) {
        if (quantidadeVendas >= 0) {
            this.quantidadeVendas = quantidadeVendas;
        }
    }

    public double getTotalVendas() {
        return totalVendas;
    }

    public void setTotalVendas(double totalVendas) {
        if (totalVendas >= 0) {
            this.totalVendas = totalVendas;
        }
    }
}
