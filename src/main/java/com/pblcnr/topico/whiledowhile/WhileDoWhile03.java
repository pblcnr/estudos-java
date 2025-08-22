package com.pblcnr.topico.whiledowhile;

import java.util.Scanner;

public class WhileDoWhile03 {
    /* Soma de números positivos:
    Peça números ao usuário até que ele digite um número negativo. Some todos os números positivos digitados e mostre o resultado no final. Use do-while. */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int soma = 0;
        int numero;

        do {
            System.out.println("Digite números para somar: ");
            numero = scanner.nextInt();
            if (numero > 0) {
                soma += numero;
            }
        } while (numero > 0);

        System.out.println("A soma dos números digitados é: " + soma);
        scanner.close();
    }
}
