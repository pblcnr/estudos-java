package com.pblcnr.topico.switchcase;

import java.util.Scanner;

public class SwitchCase01 {
    /* Dia da Semana
        Peça ao usuário um número de 1 a 7 e use switch para exibir o dia correspondente (1 = Domingo, 2 = Segunda, ...). */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite um número de 1 a 7:");
        byte num = scanner.nextByte();
        String mensagem;

        switch (num) {
            case 1:
                mensagem = "Domingo";
                break;
            case 2:
                mensagem = "Segunda";
                break;
            case 3:
                mensagem = "Terça";
                break;
            case 4:
                mensagem = "Quarta";
                break;
            case 5:
                mensagem = "Quinta";
                break;
            case 6:
                mensagem = "Sexta";
                break;
            case 7:
                mensagem = "Sábado";
                break;
            default:
                mensagem = "Número inválido! Digite um valor entre 1 e 7";
                break;
        }

        System.out.println(mensagem);
        scanner.close();
    }
}
