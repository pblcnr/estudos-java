package com.pblcnr.POO.interfaces.dois;

public class RelatorioEstoque implements Relatorio{
    private String categoria;
    private int produtosEmEstoque;
    private int produtosEmFalta;

    public RelatorioEstoque(String categoria, int produtosEmEstoque, int produtosEmFalta) {
        this.categoria = categoria;
        this.produtosEmEstoque = produtosEmEstoque;
        this.produtosEmFalta = produtosEmFalta;
    }

    @Override
    public String gerarRelatorio() {
        return "=== RELATÓRIO DE ESTOQUE ===\nCategoria: %s\nProdutos em Estoque: %d\nProdutos em Falta: %d\nTotal de Produtos: %d\nStatus: %s".formatted(categoria, produtosEmEstoque, produtosEmFalta, (produtosEmEstoque + produtosEmFalta), verificarStatus());
    }

    @Override
    public boolean salvarArquivo(String nomeArquivo) {
        if (nomeArquivo.trim().isEmpty()) {
            return false;
        }

        System.out.println("Relatório de estoque salvo em: " + nomeArquivo + ".xlsx");
        return true;
    }

    @Override
    public int obterTamanho() {
        return 5;
    }

    public String verificarStatus() {
        int totalProdutos = produtosEmEstoque + produtosEmFalta;

        if (totalProdutos > 0) {
            double percentualFalta = (double) produtosEmFalta / totalProdutos;
            if (percentualFalta > 0.5) {
                return "CRÍTICO";
            }
        }
        return "NORMAL";
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public int getProdutosEmEstoque() {
        return produtosEmEstoque;
    }

    public void setProdutosEmEstoque(int produtosEmEstoque) {
        if (produtosEmEstoque >= 0) {
            this.produtosEmEstoque = produtosEmEstoque;
        }
    }

    public int getProdutosEmFalta() {
        return produtosEmFalta;
    }

    public void setProdutosEmFalta(int produtosEmFalta) {
        if (produtosEmFalta >= 0) {
            this.produtosEmFalta = produtosEmFalta;
        }
    }
}
