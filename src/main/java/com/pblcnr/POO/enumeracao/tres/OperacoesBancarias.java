package com.pblcnr.POO.enumeracao.tres;

public final class OperacoesBancarias {
    public static boolean validarCPF(String cpf) {
        if (cpf.length() == 11) {
            for (int i = 0; i < cpf.length(); i++) {
               Character.isDigit(cpf.charAt(i));
            }
            return true;
        } else {
            return false;
        }
    }

    public static String gerarNumeroConta() {
        int numeroAleatorio = (int) (Math.random() * 100000);
        return String.valueOf(numeroAleatorio);
    }

    public static void transferir(ContaBancaria origem, ContaBancaria destino, double valor) {
        if (origem.getStatus() == StatusConta.ATIVA && destino.getStatus() == StatusConta.ATIVA && valor > 0) {
            double saldoOrigemAntes = origem.getSaldo();
            origem.sacar(valor);
            if (origem.getSaldo() < saldoOrigemAntes) {
                destino.depositar(valor);
                System.out.println("Transferência realizada");
            } else {
                System.out.println("Transferência falhou");
            }
        } else {
            System.out.println("Transferência falhou");
        }
    }
}
