package com.pblcnr.POO.interfaces.um;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== TESTE COM DADOS VÁLIDOS ===");

        // Criar objetos com dados válidos
        PagamentoCartao cartaoValido = new PagamentoCartao("1234567890123456", "João Silva", "12/2025");
        PagamentoPix pixValido = new PagamentoPix("joao@email.com", "João Silva");

        // Testar processarPagamento() com valores diferentes
        System.out.println("\n--- Testando processarPagamento() ---");
        System.out.println("Cartão - Pagamento R$ 100: " + cartaoValido.processarPagamento(100.0));
        System.out.println("PIX - Pagamento R$ 250: " + pixValido.processarPagamento(250.0));
        System.out.println("PIX - Pagamento R$ 4500: " + pixValido.processarPagamento(4500.0));

        // Testar validarDados()
        System.out.println("\n--- Testando validarDados() ---");
        System.out.println("Cartão - Dados válidos: " + cartaoValido.validarDados());
        System.out.println("PIX - Dados válidos: " + pixValido.validarDados());

        // Exibir tipo de pagamento
        System.out.println("\n--- Tipos de Pagamento ---");
        System.out.println("Cartão: " + cartaoValido.obterTipoPagamento());
        System.out.println("PIX: " + pixValido.obterTipoPagamento());

        System.out.println("\n=== TESTE COM DADOS INVÁLIDOS ===");

        // Criar objetos com dados inválidos
        PagamentoCartao cartaoInvalido = new PagamentoCartao("123456", "  ", "12/2025"); // Cartão com 6 dígitos e nome vazio
        PagamentoPix pixInvalido = new PagamentoPix("123", "Maria Santos"); // Chave PIX inválida
        PagamentoPix pixTelefone = new PagamentoPix("11987654321", "Pedro Costa"); // Telefone válido
        PagamentoPix pixCNPJ = new PagamentoPix("12345678901234", "Ana Oliveira"); // CNPJ válido

        // Testar validações com dados inválidos
        System.out.println("\n--- Testando com dados inválidos ---");
        System.out.println("Cartão inválido - Dados válidos: " + cartaoInvalido.validarDados());
        System.out.println("Cartão inválido - Pagamento R$ 50: " + cartaoInvalido.processarPagamento(50.0));

        System.out.println("PIX inválido - Dados válidos: " + pixInvalido.validarDados());
        System.out.println("PIX inválido - Pagamento R$ 100: " + pixInvalido.processarPagamento(100.0));

        // Testar PIX com telefone e CNPJ
        System.out.println("\n--- Testando PIX com diferentes tipos de chave ---");
        System.out.println("PIX telefone - Dados válidos: " + pixTelefone.validarDados());
        System.out.println("PIX telefone - Pagamento R$ 300: " + pixTelefone.processarPagamento(300.0));

        System.out.println("PIX CNPJ - Dados válidos: " + pixCNPJ.validarDados());
        System.out.println("PIX CNPJ - Pagamento R$ 1500: " + pixCNPJ.processarPagamento(1500.0));

        // Testar limites PIX
        System.out.println("\n--- Testando limites PIX ---");
        System.out.println("PIX - Valor zero: " + pixValido.processarPagamento(0.0));
        System.out.println("PIX - Valor negativo: " + pixValido.processarPagamento(-100.0));
        System.out.println("PIX - Valor acima do limite: " + pixValido.processarPagamento(5001.0));
        System.out.println("PIX - Valor no limite: " + pixValido.processarPagamento(5000.0));
    }
}