package com.example.segundoparcial.service;

import org.springframework.stereotype.Service;

@Service
public class PagoService {
    public boolean procesarPago(String tarjeta, double monto) {
        System.out.println("[PAGO] Procesando $" + monto + " a la tarjeta: " + tarjeta);
        return true;
    }
}