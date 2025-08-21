package com.pblcnr.POO.classesabstratas.dois;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Criando lista com 2 funcionários de cada tipo
        List<Funcionario> funcionarios = new ArrayList<>();

        // 2 Funcionários CLT
        funcionarios.add(new FuncionarioCLT("João Silva", "12345678901", 3000.0, TipoContrato.CLT, 10, 50.0));
        funcionarios.add(new FuncionarioCLT("Maria Santos", "98765432100", 3500.0, TipoContrato.CLT, 5, 60.0));

        // 2 Terceirizados
        funcionarios.add(new Terceirizado("Pedro Oliveira", "11122233344", 0.0, TipoContrato.TERCEIRIZADO, 160, 25.0));
        funcionarios.add(new Terceirizado("Ana Costa", "55566677788", 0.0, TipoContrato.TERCEIRIZADO, 120, 30.0));

        // 2 Estagiários
        funcionarios.add(new Estagiario("Carlos Lima", "99988877766", 800.0, TipoContrato.ESTAGIARIO, "UFMG", 25));
        funcionarios.add(new Estagiario("Lucia Ferreira", "44455566677", 900.0, TipoContrato.ESTAGIARIO, "PUC", 22));

        // Exibindo informações de todos os funcionários
        for (Funcionario funcionario : funcionarios) {
            funcionario.exibirResumo();

        }

        // Calculando folha de pagamento total
        double folhaPagamentoTotal = 0;
        for (Funcionario funcionario : funcionarios) {
            folhaPagamentoTotal += funcionario.calcularSalarioFinal();
        }
        System.out.println();
        System.out.println("Folha de pagamento total: " + folhaPagamentoTotal);
        System.out.println("------------------------");

        // Calculando total de beneficios da empresa
        double beneficiosTotais = 0;
        for (Funcionario funcionario : funcionarios) {
                beneficiosTotais += funcionario.calcularBeneficios();

        }
        System.out.println();
        System.out.println("Folha de beneficios total: " + beneficiosTotais);
        System.out.println("------------------------");

        // Listando funcionários que fizeram hora extra
        System.out.println("Funcionários que fizeram horas extra:");
        for (Funcionario funcionario : funcionarios) {
            if (funcionario instanceof FuncionarioCLT && ((FuncionarioCLT) funcionario).getHorasExtras() > 0) {
                System.out.println(funcionario.getNome());
            }
        }

        System.out.println();
        System.out.println("------------------------");

        // Verificação de estagiários que podem ser efetivados
        System.out.println("Estagiários que podem ser efetivados:");
        for (Funcionario funcionario : funcionarios) {
            if (funcionario instanceof Estagiario && ((Estagiario) funcionario).podeSerEfetivado()) {
                System.out.println(funcionario.getNome());
            }
        }
    }
}
