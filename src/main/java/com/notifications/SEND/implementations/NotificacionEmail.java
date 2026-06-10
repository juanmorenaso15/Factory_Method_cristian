package com.notifications.SEND.implementations;

import com.notifications.SEND.interfaces.Notificacion;
import org.springframework.stereotype.Component;

@Component
public class NotificacionEmail implements Notificacion {

    @Override

    /**
     * Envía una notificación por email
     * 
     * @return Mensaje indicando el resultado de la operación
     */
    public String send() {
        return "Email enviado exitosamente";
    }
}
