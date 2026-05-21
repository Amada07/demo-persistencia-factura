package com.demo.persistencia.demopersistencia.controllers;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.persistencia.demopersistencia.entidades.DetalleFactura;
import com.demo.persistencia.demopersistencia.services.DetalleFacturaService;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*") //pruebas locales.
public class DetalleFacturaController {

    @Autowired
    private DetalleFacturaService detalleFacturaService;

    @PostMapping("/crearDetalleFactura")
    public ResponseEntity<List<DetalleFactura>> crearDetalleFactura(@RequestBody List<DetalleFactura> detallesFactura) {
        List<DetalleFactura> detallesGuardados = detalleFacturaService.guardarDetalleFactura(detallesFactura);
        return ResponseEntity.status(HttpStatus.CREATED).body(detallesGuardados);
    }

}
