package com.example.segundoparcial.service;

import org.springframework.stereotype.Service;

@Service
public class InventarioService {
    public boolean verificarYDescontar(String productoId, int cantidad) {
        System.out.println("[INVENTARIO] Descontando " + cantidad + " unidades de: " + productoId);
        return true;
    }
}