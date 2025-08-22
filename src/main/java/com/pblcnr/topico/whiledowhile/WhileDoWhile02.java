package com.pblcnr.topico.whiledowhile;

import java.util.Scanner;

public class WhileDoWhile02 {
    /* Menu com do-while:
    Crie um menu simples que aparece até o usuário digitar a opção 0 para sair. Use do-while para garantir que o menu apareça pelo menos uma vez. */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String menu = """
                Selecione uma operação:
                1 - Conta
                2 - Saque
                3 - Deposito
                0 - Sair
                """;
        int digito;

        do {
            System.out.println(menu);
            digito = scanner.nextInt();

            switch (digito) {
                case 1 -> System.out.println("Você selecionou a opção Conta...");
                case 2 -> System.out.println("Você selecionou a opção Saque");
                case 3 -> System.out.println("Você selecionou a opção Deposito");
                case 0 -> System.out.println("Saindo do Menu...");
                default -> System.out.println("Selecione uma opcão válida.");
            }
        } while (digito != 0);

        scanner.close();
    }
}
