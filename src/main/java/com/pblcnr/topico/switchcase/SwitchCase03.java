package com.pblcnr.topico.switchcase;

import java.util.Scanner;

public class SwitchCase03 {
    /* Classificação de Notas
        Peça uma nota de 0 a 10. Use switch para exibir:
        10: "Excelente"
        8 ou 9: "Ótimo"
        6 ou 7: "Bom"
        4 ou 5: "Regular"
        0 a 3: "Insuficiente" */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite uma nota de 0 a 10:");
        byte nota = scanner.nextByte();
        String mensagem;

        /* Enhanced switch
        String mensagem = switch (nota) {
            case 10 -> "Excelente";
            case 9, 8 -> "Ótimo";
            case 7, 6 -> "Bom";
            case 5, 4 -> "Regular";
            case 3, 2, 1, 0 -> "Insuficiente";
            default -> "Número inválido. Digite uma nota de 0 a 10";
        }; */

        switch (nota) {
            case 10:
                mensagem = "Excelente";
                break;
            case 9, 8:
                mensagem = "Ótimo";
                break;
            case 7, 6:
                mensagem = "Bom";
                break;
            case 5, 4:
                mensagem = "Regular";
                break;
            case 3, 2, 1, 0:
                mensagem = "Insuficiente";
                break;
            default:
                mensagem = "Número inválido. Digite uma nota de 0 a 10";
                break;
        }

        System.out.println(mensagem);
        scanner.close();
    }
}
