package com.mcc_tectijuana.sisgedu.sisgedu_backend.event;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.event.EventListener;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
public class IncentivoEventListener {

    @Autowired
    private JavaMailSender mailSender; // Inyectamos el servicio de Gmail

    @Async // <--- Esto crea el HILO SECUNDARIO (Segundo plano)
    @EventListener
    public void manejarIncentivoOtorgado(IncentivoOtorgadoEvent evento) {

        System.out.println("--- [HILO] Iniciando envío de correo a: " + evento.getEmailDestino() + " ---");

        try {
            // Construimos el correo
            SimpleMailMessage mensaje = new SimpleMailMessage();
            mensaje.setTo(evento.getEmailDestino());
            mensaje.setSubject("¡Felicidades! Has recibido un Incentivo Deportivo 🏆");
            mensaje.setText(evento.getMensaje() + "\n\nAtentamente,\nLa Administración de SISGEDU.");

            // Enviamos el correo (Esto toma unos segundos)
            mailSender.send(mensaje);

            System.out.println("--- [HILO] ✅ Correo enviado exitosamente ---");

        } catch (Exception e) {
            System.err.println("--- [HILO] ❌ Error enviando correo: " + e.getMessage());
            e.printStackTrace();
        }
    }
}