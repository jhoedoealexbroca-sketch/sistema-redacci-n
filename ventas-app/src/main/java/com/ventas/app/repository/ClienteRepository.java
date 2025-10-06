package com.ventas.app.repository;

import com.ventas.app.domain.Cliente;

import java.util.List;
import java.util.Optional;

public interface ClienteRepository {

    Cliente guardar(Cliente cliente);

    Optional<Cliente> buscarPorDocumento(String documento);

    List<Cliente> buscarPorNombre(String nombreParcial);
}
