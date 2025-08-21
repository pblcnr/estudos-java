package com.pblcnr.POO.enumeracao.dois;

import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private final int numero;
    private StatusPedido status;
    private List<Produto> produtos = new ArrayList<>();
    private final String cliente;
    private final double TAXA_ENTREGA = 15.0;
    private final int LIMITE_PRODUTOS = 10;

    public Pedido(String cliente, int numero) {
        this.cliente = cliente;
        this.numero = numero;
        status = StatusPedido.CRIADO;
    }

    public final void adicionarProduto(Produto produto) {
        if (produtos.size() < LIMITE_PRODUTOS) {
            produtos.add(produto);
        }
    }

    public void confirmarPedido() {
        if (!produtos.isEmpty() && status == StatusPedido.CRIADO) {
            status = StatusPedido.CONFIRMADO;
        }
    }

    public double calcularTotal() {
        double valorTotal = 0;
        for (Produto produto : produtos) {
            valorTotal += produto.calcularPrecoFinal();
        }
        return valorTotal + TAXA_ENTREGA;
    }

    public void exibirResumo() {
        System.out.println("Número do pedido: " + numero);
        System.out.println("Status do pedido: " + status);
    }

    public void exibirResumo(boolean comDetalhes) {
        if (comDetalhes) {
            exibirResumo();
            System.out.println("Cliente: " + cliente);
            System.out.println("Produtos: ");
            for (Produto produto : produtos) {
                System.out.println(produto);
                System.out.println(produto.calcularPrecoFinal());
            }
            System.out.println("Valor final: " + calcularTotal());
        }
    }
}
