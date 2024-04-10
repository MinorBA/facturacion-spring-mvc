package org.grupo_e.proyecto1_grupoe.data.service.impl;

import org.grupo_e.proyecto1_grupoe.data.dto.ClienteDto;
import org.grupo_e.proyecto1_grupoe.data.repository.ClienteRepository;
import org.grupo_e.proyecto1_grupoe.data.service.ClienteService;
import org.grupo_e.proyecto1_grupoe.logic.models.Cliente;

import java.util.List;

public class ClienteServiceImpl implements ClienteService {
    private ClienteRepository clienteRepository;

    public ClienteServiceImpl(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    @Override
    public ClienteDto findClienteById(long id) {
        return null;
    }

    @Override
    public Cliente saveCliente(ClienteDto clienteDto) {
        return null;
    }

    @Override
    public void updateCliente(ClienteDto clienteDto) {

    }

    @Override
    public void deleteCliente(long id) {

    }

    @Override
    public List<ClienteDto> findAllCliente() {
        return null;
    }
}
