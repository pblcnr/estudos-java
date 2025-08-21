package com.pblcnr.POO.enumeracao.tres;

public class Main {
    public static void main(String[] args) {
        // Criando contas especiais
        ContaEspecial contaEspecial1 = new ContaEspecial(OperacoesBancarias.gerarNumeroConta(), "Alice");
        ContaEspecial contaEspecial2 = new ContaEspecial(OperacoesBancarias.gerarNumeroConta(), "Bob");

        // Criando contas simples (corrente e poupança)
        ContaSimples contaCorrente = new ContaSimples(OperacoesBancarias.gerarNumeroConta(), "Carlos", TipoConta.CORRENTE);
        ContaSimples contaPoupanca = new ContaSimples(OperacoesBancarias.gerarNumeroConta(), "Diana", TipoConta.POUPANCA);

        // Testando depósitos
        contaEspecial1.depositar(2000);
        contaEspecial2.depositar(1000);
        contaCorrente.depositar(500);
        contaPoupanca.depositar(300);

        // Testando saques respeitando limites
        contaEspecial1.sacar(2500); // dentro do limite premium
        contaEspecial2.sacar(7000); // acima do limite premium
        contaCorrente.sacar(1200);  // dentro do limite corrente
        contaPoupanca.sacar(400);   // acima do saldo poupança

        // Testando transferência entre contas
        OperacoesBancarias.transferir(contaEspecial1, contaCorrente, 500);
        OperacoesBancarias.transferir(contaCorrente, contaPoupanca, 200);

        // Testando validação de CPF
        System.out.println("CPF válido: " + OperacoesBancarias.validarCPF("12345678901")); // true
        System.out.println("CPF inválido (tamanho): " + OperacoesBancarias.validarCPF("12345")); // false
        System.out.println("CPF inválido (caractere): " + OperacoesBancarias.validarCPF("1234567890A")); // false

        // Gerando números de conta
        System.out.println("Número de conta gerado: " + OperacoesBancarias.gerarNumeroConta());
        System.out.println("Número de conta gerado: " + OperacoesBancarias.gerarNumeroConta());

        // Testando bloqueio/desbloqueio de contas
        contaCorrente.bloquearConta();
        contaCorrente.depositar(100); // deve exibir mensagem de conta bloqueada
        contaCorrente.desbloquearConta();
        contaCorrente.depositar(100); // deve funcionar
    }
}
