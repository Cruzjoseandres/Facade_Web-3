package com.example.segundoparcial.facade;

import com.example.segundoparcial.service.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CompraFacade {

    private final InventarioService inventario;
    private final PagoService pago;
    private final EnvioService envio;
    private final NotificacionService notificacion;

    public CompraFacade(InventarioService inventario, PagoService pago, EnvioService envio, NotificacionService notificacion) {
        this.inventario = inventario;
        this.pago = pago;
        this.envio = envio;
        this.notificacion = notificacion;
    }

    @Transactional
    public String procesarCompra(String productoId, int cantidad, double monto, String tarjeta, String email, String direccion) {

        if (!inventario.verificarYDescontar(productoId, cantidad)) {
            throw new RuntimeException("Error: Sin inventario.");
        }

        if (!pago.procesarPago(tarjeta, monto)) {
            throw new RuntimeException("Error: Pago rechazado.");
        }

        String tracking = envio.prepararEnvio(direccion);
        notificacion.enviarEmailConfirmacion(email, tracking);

        return "Compra exitosa. Guía: " + tracking;
    }
}