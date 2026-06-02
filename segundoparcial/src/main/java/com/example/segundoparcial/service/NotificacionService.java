package com.example.segundoparcial.service;

import org.springframework.stereotype.Service;

@Service
public class NotificacionService {
    public void enviarEmailConfirmacion(String email, String tracking) {
        System.out.println("[NOTIFICACIÓN] Enviando correo a " + email + " con guía " + tracking);
    }
}