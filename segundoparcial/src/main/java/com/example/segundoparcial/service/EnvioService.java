package com.example.segundoparcial.service;

import org.springframework.stereotype.Service;

@Service
public class EnvioService {
    public String prepararEnvio(String direccion) {
        System.out.println("[ENVÍO] Preparando paquete para: " + direccion);
        return "TRACK-" + (int)(Math.random() * 1000);
    }
}