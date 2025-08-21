package com.pblcnr.topico.estruturascondicionais;

import java.util.Scanner;

public class EstruturasCondicionais03 {
    /*  Validação de Senha
        Peça ao usuário para digitar uma senha. Se a senha for igual a "java123", exiba "Acesso permitido". Caso contrário, exiba "Acesso negado". Use apenas if e else. */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite uma senha: ");
        String senha = scanner.nextLine();
        String mensagem;

        if (senha.equals("java123")) {
            mensagem = "Acesso permitido";
        } else {
            mensagem = "Acesso negado";
        }

        System.out.println(mensagem);
        scanner.close();
    }
}
