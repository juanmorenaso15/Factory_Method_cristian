package com.notifications.SEND.implementations;

import com.notifications.SEND.interfaces.Notificacion;
import org.springframework.stereotype.Component;

@Component
public class NotificacionSMS implements Notificacion {
    @Override

    /**
     * Envía una notificación por SMS
     * 
     * @return Mensaje indicando el resultado de la operación
     */
    public String send() {
        return "SMS enviado exitosamente";
    }
}
