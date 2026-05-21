package com.demo.persistencia.demopersistencia.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.persistencia.demopersistencia.entidades.Cliente;
import com.demo.persistencia.demopersistencia.repositorio.ClienteRepository;

@Service
public class ClienteService  {
    @Autowired
    private ClienteRepository clienteRepository;

    public List<Cliente> consultarEmpleados() {
        return (List<Cliente>) clienteRepository.findAll();
    }

    public Optional<Cliente> buscarCliente(String nit){
        return clienteRepository.findByNit(nit);
    }

    public Cliente registEmpleados(Cliente cliente) {

        System.out.println("Servicio trae" + cliente.toString());
        return clienteRepository.save(cliente);

    }
}
