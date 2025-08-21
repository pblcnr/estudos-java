package com.pblcnr.topico.estruturascondicionais;

import java.util.Scanner;

public class EstruturasCondicionais01 {
    /* Verificação de Par ou Ímpar
       Peça ao usuário para digitar um número inteiro e utilize uma estrutura if para verificar se ele é par ou ímpar. Exiba a mensagem correspondente. */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite um número: ");
        int num = scanner.nextInt();
        String mensagem;

        if (num % 2 == 0) {
            mensagem = "O número é par";
        } else {
            mensagem = "O número é ímpar";
        }

        System.out.println(mensagem);
        scanner.close();
    }
}
