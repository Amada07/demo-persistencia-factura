package com.demo.persistencia.demopersistencia.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.persistencia.demopersistencia.dto.ClienteDto;
import com.demo.persistencia.demopersistencia.entidades.Cliente;
import com.demo.persistencia.demopersistencia.services.ClienteService;


@RestController
@RequestMapping("/api/")
@CrossOrigin(origins = "*") //pruebas locales.
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    @GetMapping("/listarClientes")
    public List<Cliente> consultarEmpleados() {
        return clienteService.consultarEmpleados();
    }

    @GetMapping("/cliente/{nit}")
    public Optional<Cliente> buscarCliente(@PathVariable String nit){
        return clienteService.buscarCliente(nit);
    }

    @PostMapping("/registrarCliente")
    public Cliente registrarEmpleado(@RequestBody ClienteDto clienteJson) {

        Cliente cliente = new Cliente();

        cliente.setNombre(clienteJson.getNombre());
        cliente.setDireccion(clienteJson.getDireccion());
        cliente.setNit(clienteJson.getNit());

        System.out.println("valor a persistir " + cliente.toString());

       
        return clienteService.registEmpleados(cliente);

    }

}
