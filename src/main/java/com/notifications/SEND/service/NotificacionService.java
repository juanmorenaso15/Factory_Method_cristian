package com.notifications.SEND.service;

import com.notifications.SEND.factory.NotificacionFactory;
import com.notifications.SEND.interfaces.Notificacion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class NotificacionService {

    @Autowired

    /**
     * Fábrica de notificaciones
     */
    private NotificacionFactory factory;

    /**
     * Envía una notificación según el tipo especificado
     * 
     * @param type El tipo de notificación (email, sms, whatsapp)
     * @return Mensaje indicando el resultado de la operación
     * @throws IllegalAccessException Si el tipo de notificación no es soportado
     */
    public String enviarNotificacion(String type) throws IllegalAccessException {
        Notificacion notificacion = factory.crearNotificacion(type);
        return notificacion.send();
    }
}
