package com.pblcnr.POO.classesabstratas.tres;

public class Main {
    public static void main(String[] args) {
        // Criar 2 contas de cada tipo
        ContaCorrente cc1 = new ContaCorrente("001", "João", 500.0);
        ContaCorrente cc2 = new ContaCorrente("002", "Maria", 1000.0);

        ContaPoupanca cp1 = new ContaPoupanca("003", "Pedro", 0.05);
        ContaPoupanca cp2 = new ContaPoupanca("004", "Ana", 0.03);

        ContaInvestimento ci1 = new ContaInvestimento("005", "Carlos", 0.08);
        ContaInvestimento ci2 = new ContaInvestimento("006", "Lucia", 0.06);

        // Fazer depósitos
        cc1.depositar(2000.0);
        cc2.depositar(1500.0);
        cp1.depositar(3000.0);
        cp2.depositar(2500.0);
        ci1.depositar(5000.0);
        ci2.depositar(4000.0);

        // Testar saques
        cc1.sacar(2200.0); // Usa limite
        cp1.sacar(500.0);
        ci1.sacar(1000.0); // Mantém saldo mínimo

        // Aplicar taxas
        cc1.aplicarTaxa();
        cc2.aplicarTaxa();
        cp1.aplicarTaxa();
        cp2.aplicarTaxa();
        ci1.aplicarTaxa();
        ci2.aplicarTaxa();

        // Aplicar rendimentos
        cp1.aplicarRendimento();
        cp2.aplicarRendimento();
        ci1.aplicarRentabilidade();
        ci2.aplicarRentabilidade();

        // Fazer investimentos
        ci1.investir(2000.0);
        ci2.investir(1500.0);

        // Exibir extratos
        System.out.println("=== EXTRATOS ===");
        cc1.exibirExtrato();
        System.out.println();
        cc2.exibirExtrato();
        System.out.println();
        cp1.exibirExtrato();
        System.out.println();
        cp2.exibirExtrato();
        System.out.println();
        ci1.exibirExtrato();
        System.out.println();
        ci2.exibirExtrato();

        // Calcular patrimônio total
        double patrimonioTotal = cc1.getSaldo() + cc2.getSaldo() +
                cp1.getSaldo() + cp2.getSaldo() +
                ci1.getSaldo() + ci2.getSaldo() +
                ci1.getSaldoInvestido() + ci2.getSaldoInvestido();

        System.out.println("\n=== PATRIMÔNIO TOTAL DO BANCO ===");
        System.out.println("R$ " + patrimonioTotal);
    }
}
