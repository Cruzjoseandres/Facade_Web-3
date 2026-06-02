package com.example.segundoparcial.controller;

import com.example.segundoparcial.dto.CompraRequest;
import com.example.segundoparcial.facade.CompraFacade;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/compras")
public class CompraController {

    private final CompraFacade compraFacade;

    public CompraController(CompraFacade compraFacade) {
        this.compraFacade = compraFacade;
    }

    @PostMapping("/checkout")
    public ResponseEntity<String> checkout(@RequestBody CompraRequest request) {
        String resultado = compraFacade.procesarCompra(
                request.getProductoId(),
                request.getCantidad(),
                request.getMonto(),
                request.getTarjeta(),
                request.getEmail(),
                request.getDireccion()
        );

        return ResponseEntity.ok(resultado);
    }
}