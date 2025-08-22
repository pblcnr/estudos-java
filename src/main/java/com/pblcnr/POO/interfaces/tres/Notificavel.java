package com.pblcnr.POO.interfaces.tres;

public interface Notificavel {
    boolean enviarNotificacao(String mensagem);
    void configurarDestinatario(String destinatario);
    String obterStatus();
}
