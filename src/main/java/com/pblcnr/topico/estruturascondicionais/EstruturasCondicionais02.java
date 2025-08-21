package com.pblcnr.topico.estruturascondicionais;

import java.util.Scanner;

public class EstruturasCondicionais02 {
    /* Maior de Três Números
            Solicite três números inteiros ao usuário e utilize estruturas if para determinar qual deles é o maior. Exiba o maior número. */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o primeiro número:");
        int num1 = scanner.nextInt();
        System.out.println("Digite o segundo número:");
        int num2 = scanner.nextInt();
        System.out.println("Digite o terceiro número:");
        int num3 = scanner.nextInt();

        int maior = num1;

        if (num2 > maior) {
            maior = num2;
        }

        if (num3 > maior) {
            maior = num3;
        }

        System.out.println("O maior número é: " + maior);
        scanner.close();
    }
}
