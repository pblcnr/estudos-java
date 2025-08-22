package com.pblcnr.POO.interfaces.tres;

public class NotificacaoSMS implements Notificavel {
    private String telefoneDestinatario;
    private int limite;
    private int enviados;

    public NotificacaoSMS(int limite) {
        this.limite = limite;
        telefoneDestinatario = "";
        enviados = 0;
    }

    @Override
    public boolean enviarNotificacao(String mensagem) {
        if (enviados >= limite || telefoneDestinatario.trim().isEmpty() || telefoneDestinatario.length() != 11 || mensagem.trim().isEmpty() || mensagem.length() > 160) {
            return false;
        }

        System.out.println("SMS enviado para " + telefoneDestinatario + ": " + mensagem);
        enviados++;
        return true;
    }

    @Override
    public void configurarDestinatario(String destinatario) {
        if (destinatario.length() != 11 || !destinatario.matches("\\d{11}")) {
            System.out.println("Telefone inválido");
            return;
        }
        telefoneDestinatario = destinatario;
    }

    @Override
    public String obterStatus() {
        if (enviados >= limite) {
            return "LIMITE_ATINGIDO";
        }

        if (telefoneDestinatario.trim().isEmpty()) {
            return "SEM_DESTINATARIO";
        }

        return "DISPONIVEL";
    }

    public void resetarContador() {
        setEnviados(0);
    }

    public int smsRestantes() {
        return limite - enviados;
    }

    public int getEnviados() {
        return enviados;
    }

    public void setEnviados(int enviados) {
        this.enviados = enviados;
    }

    public int getLimite() {
        return limite;
    }

    public void setLimite(int limite) {
        if (limite > 0) {
            this.limite = limite;
        }
    }

    public String getTelefoneDestinatario() {
        return telefoneDestinatario;
    }

    public void setTelefoneDestinatario(String telefoneDestinatario) {
        this.telefoneDestinatario = telefoneDestinatario;
    }
}
