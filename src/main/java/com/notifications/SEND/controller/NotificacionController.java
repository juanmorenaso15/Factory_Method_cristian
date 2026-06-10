package com.notifications.SEND.controller;

import com.notifications.SEND.service.NotificacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/notificaciones")
public class NotificacionController {

    /** Servicio de notificaciones */
    @Autowired
    private NotificacionService notificacionService;

    /**
     * Enviar una notificación por email
     * 
     * @return Respuesta con el resultado de la operación
     */
    @GetMapping("/email")
    public ResponseEntity<String> sendEmail() {
        try {
            String resultado = notificacionService.enviarNotificacion("email");
            return ResponseEntity.ok(resultado);
        } catch (IllegalAccessException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error interno: " + e.getMessage());
        }
    }

    /**
     * Enviar una notificación por SMS
     * 
     * @return Respuesta con el resultado de la operación
     */
    @GetMapping("/sms")
    public ResponseEntity<String> sendSMS() {
        try {
            String resultado = notificacionService.enviarNotificacion("sms");
            return ResponseEntity.ok(resultado);
        } catch (IllegalAccessException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error interno: " + e.getMessage());
        }
    }

    /**
     * Enviar una notificación por WhatsApp
     * 
     * @return Respuesta con el resultado de la operación
     */
    @GetMapping("/whatsapp")
    public ResponseEntity<String> sendWhatsApp() {
        try {
            String resultado = notificacionService.enviarNotificacion("whatsapp");
            return ResponseEntity.ok(resultado);
        } catch (IllegalAccessException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error interno: " + e.getMessage());
        }
    }

}