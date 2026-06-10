package com.notifications.SEND.factory;

import com.notifications.SEND.interfaces.Notificacion;
import com.notifications.SEND.implementations.*;
import org.springframework.stereotype.Component;

@Component
public class NotificacionFactory {

    /**
     * Crea una instancia de Notificación según el tipo especificado
     * 
     * @param type El tipo de notificación (email, sms, whatsapp)
     * @return Una instancia de Notificación correspondiente al tipo
     * @throws IllegalAccessException Si el tipo de notificación no es soportado
     */
    public Notificacion crearNotificacion(String type) throws IllegalAccessException {
        return switch (type.toLowerCase()) {
            case "email" -> new NotificacionEmail();
            case "sms" -> new NotificacionSMS();
            case "whatsapp" -> new NotificacionWhatsApp();
            default -> throw new IllegalAccessException("Tipo de notificación no soportado: " + type);
        };
    }
}
