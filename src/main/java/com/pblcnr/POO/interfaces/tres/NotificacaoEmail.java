package com.pblcnr.POO.interfaces.tres;

public class NotificacaoEmail implements Notificavel {
    private String emailDestinatario;
    private String assunto;
    private boolean ativo;

    public NotificacaoEmail(String assunto) {
        this.assunto = assunto;
        emailDestinatario = "";
        ativo = true;
    }

    @Override
    public boolean enviarNotificacao(String mensagem) {
        if (!ativo || emailDestinatario.trim().isEmpty() || !emailDestinatario.contains("@") || mensagem.trim().isEmpty()) {
            return false;
        }

        System.out.println("Email enviado para " + emailDestinatario + " - Assunto: " + assunto + " - Mensagem: " + mensagem);
        return true;
    }

    @Override
    public void configurarDestinatario(String destinatario) {
        if (!destinatario.contains("@")) {
            System.out.println("Email inválido");
            return;
        }
        emailDestinatario = destinatario;
    }

    @Override
    public String obterStatus() {
        if (!ativo) {
            return "INATIVO";
        }
        return "ATIVO";
    }

    public void alternarStatus() {
        if (ativo) {
            setAtivo(false);
            return;
        }
        setAtivo(true);
    }

    public String getAssunto() {
        return assunto;
    }

    public void setAssunto(String assunto) {
        this.assunto = assunto;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    public String getEmailDestinatario() {
        return emailDestinatario;
    }

    public void setEmailDestinatario(String emailDestinatario) {
        this.emailDestinatario = emailDestinatario;
    }
}
