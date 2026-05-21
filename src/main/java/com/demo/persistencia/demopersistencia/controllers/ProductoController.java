package com.demo.persistencia.demopersistencia.controllers;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.persistencia.demopersistencia.entidades.Producto;
import com.demo.persistencia.demopersistencia.services.ProductoService;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*") //pruebas locales.
public class ProductoController {

    @Autowired
    private ProductoService productoService;

    @GetMapping("/producto/{id}")
    public Optional<Producto> buscar(@PathVariable Long id){
        return productoService.buscar(id);
    }

}
