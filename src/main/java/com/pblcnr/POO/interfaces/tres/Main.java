package com.pblcnr.POO.interfaces.tres;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE NOTIFICAÇÕES ===\n");

        // Criar objetos
        NotificacaoEmail email = new NotificacaoEmail("Promoção");
        NotificacaoSMS sms = new NotificacaoSMS(5);

        // Configurar destinatários válidos
        System.out.println("--- Configurando destinatários válidos ---");
        email.configurarDestinatario("cliente@email.com");
        sms.configurarDestinatario("11987654321");

        // Verificar status inicial
        System.out.println("\n--- Status inicial ---");
        System.out.println("Email status: " + email.obterStatus());
        System.out.println("SMS status: " + sms.obterStatus());
        System.out.println("SMS restantes: " + sms.smsRestantes());

        // Enviar 3 notificações por email
        System.out.println("\n--- Enviando 3 emails ---");
        System.out.println("Email 1: " + email.enviarNotificacao("Desconto de 20% em todos os produtos!"));
        System.out.println("Email 2: " + email.enviarNotificacao("Frete grátis para compras acima de R$ 100"));
        System.out.println("Email 3: " + email.enviarNotificacao("Últimas peças da coleção"));

        // Enviar 6 notificações por SMS (testando limite)
        System.out.println("\n--- Enviando 6 SMS (limite = 5) ---");
        System.out.println("SMS 1: " + sms.enviarNotificacao("Oferta especial!"));
        System.out.println("SMS 2: " + sms.enviarNotificacao("Promoção relâmpago"));
        System.out.println("SMS 3: " + sms.enviarNotificacao("Desconto imperdível"));
        System.out.println("SMS 4: " + sms.enviarNotificacao("Últimas horas"));
        System.out.println("SMS 5: " + sms.enviarNotificacao("Oferta válida hoje"));
        System.out.println("SMS 6 (acima do limite): " + sms.enviarNotificacao("Esta mensagem não será enviada"));

        // Verificar status após envios
        System.out.println("\n--- Status após envios ---");
        System.out.println("Email status: " + email.obterStatus());
        System.out.println("SMS status: " + sms.obterStatus());
        System.out.println("SMS restantes: " + sms.smsRestantes());

        // Testar destinatários inválidos
        System.out.println("\n--- Testando destinatários inválidos ---");
        email.configurarDestinatario("emailinvalido");
        sms.configurarDestinatario("123456"); // Menos de 11 dígitos
        sms.configurarDestinatario("1198765432a"); // Contém letra

        // Usar métodos próprios
        System.out.println("\n--- Usando métodos próprios ---");

        // Alternar status do email
        System.out.println("Email ativo antes: " + email.isAtivo());
        email.alternarStatus();
        System.out.println("Email ativo após alternar: " + email.isAtivo());
        System.out.println("Tentativa de envio com email inativo: " + email.enviarNotificacao("Teste"));

        email.alternarStatus(); // Voltar para ativo
        System.out.println("Email ativo após alternar novamente: " + email.isAtivo());

        // Resetar contador do SMS
        System.out.println("\nSMS enviados antes do reset: " + sms.getEnviados());
        sms.resetarContador();
        System.out.println("SMS enviados após reset: " + sms.getEnviados());
        System.out.println("SMS status após reset: " + sms.obterStatus());
        System.out.println("SMS restantes após reset: " + sms.smsRestantes());

        // Testar envio após reset
        System.out.println("\n--- Testando envio após reset ---");
        System.out.println("SMS após reset: " + sms.enviarNotificacao("Mensagem após reset"));

        // Testar mensagem SMS muito longa (>160 caracteres)
        System.out.println("\n--- Testando limite de caracteres SMS ---");
        String mensagemLonga = "Esta é uma mensagem muito longa para testar o limite de 160 caracteres no SMS. Vamos ver se a validação funciona corretamente quando excedemos este limite estabelecido.";
        System.out.println("Caracteres da mensagem: " + mensagemLonga.length());
        System.out.println("SMS mensagem longa: " + sms.enviarNotificacao(mensagemLonga));
    }
}