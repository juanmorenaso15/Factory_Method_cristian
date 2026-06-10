package com.notifications.SEND.implementations;

import com.notifications.SEND.interfaces.Notificacion;
import org.springframework.stereotype.Component;

@Component
public class NotificacionWhatsApp implements Notificacion {
    @Override

    /**
     * Envía una notificación por WhatsApp
     * 
     * @return Mensaje indicando el resultado de la operación
     */
    public String send() {
        return "Mensade de WhatsApp enviado exitosamente";
    }
}
