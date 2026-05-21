package com.demo.persistencia.demopersistencia.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.persistencia.demopersistencia.entidades.DetalleFactura;
import com.demo.persistencia.demopersistencia.repositorio.DetalleFacturaRepository;

@Service
public class DetalleFacturaService {

    @Autowired
    private DetalleFacturaRepository detalleFacturaRepository;

    public List<DetalleFactura> guardarDetalleFactura(List<DetalleFactura> detallesFactura) {
            if (detallesFactura == null || detallesFactura.isEmpty()) {

                throw new IllegalArgumentException(
                "El detalle de factura no puede venir vacío"
            );
        }

        return detalleFacturaRepository.saveAll(detallesFactura);
    }

    public List<DetalleFactura> obtenerTodosLosDetallesFactura() {
        return detalleFacturaRepository.findAll();
    }

}
