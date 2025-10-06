package com.ventas.app.service;

import com.ventas.app.domain.Cliente;
import com.ventas.app.repository.ClienteRepository;

import java.util.List;

public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public Cliente registrarCliente(Cliente cliente) {
        return clienteRepository.guardar(cliente);
    }

    public List<Cliente> buscarPorNombre(String nombreParcial) {
        return clienteRepository.buscarPorNombre(nombreParcial);
    }
}
