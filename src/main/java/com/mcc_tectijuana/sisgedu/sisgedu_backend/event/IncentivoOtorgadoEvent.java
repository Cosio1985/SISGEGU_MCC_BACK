package com.mcc_tectijuana.sisgedu.sisgedu_backend.event;

import org.springframework.context.ApplicationEvent;

public class IncentivoOtorgadoEvent extends ApplicationEvent {

    private String mensaje;
    private String emailDestino; // <--- Importante para el correo real

    public IncentivoOtorgadoEvent(Object source, String mensaje, String emailDestino) {
        super(source);
        this.mensaje = mensaje;
        this.emailDestino = emailDestino;
    }

    // Getters necesarios
    public String getMensaje() { return mensaje; }
    public String getEmailDestino() { return emailDestino; }
}