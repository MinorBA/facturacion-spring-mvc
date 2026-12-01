package org.grupo_e.proyecto1_grupoe.data.service.impl;

import org.grupo_e.proyecto1_grupoe.data.dto.ClienteDto;
import org.grupo_e.proyecto1_grupoe.data.repository.ClienteRepository;
import org.grupo_e.proyecto1_grupoe.data.repository.ProvedorRepository;
import org.grupo_e.proyecto1_grupoe.data.service.ClienteService;
import org.grupo_e.proyecto1_grupoe.logic.models.Cliente;
import org.grupo_e.proyecto1_grupoe.logic.models.Provedor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

import static org.grupo_e.proyecto1_grupoe.data.mapper.ClienteMapper.mapToClienteDto;
import static org.grupo_e.proyecto1_grupoe.data.mapper.ClienteMapper.mapToCliente;

@Service
public class ClienteServiceImpl implements ClienteService {
    private ClienteRepository clienteRepository;
    private ProvedorRepository provedorRepository;

    @Autowired
    public ClienteServiceImpl(ClienteRepository clienteRepository, ProvedorRepository provedorRepository) {
        this.clienteRepository = clienteRepository;
        this.provedorRepository = provedorRepository;
    }

    @Override
    public ClienteDto findClienteById(long id) {
        Cliente cliente = clienteRepository.findById(id).get();
        return mapToClienteDto(cliente);
    }

    @Override
    public void saveCliente(Long provedorId, ClienteDto clienteDto) {
        Provedor provedor = provedorRepository.findById(provedorId).get();
        Cliente cliente = mapToCliente(clienteDto);
        cliente.setProvedor(provedor);
        clienteRepository.save(cliente);
    }

    @Override
    public void updateCliente(ClienteDto clienteDto) {
        Cliente cliente = mapToCliente(clienteDto);
        clienteRepository.save(cliente);
    }

    @Override
    public void deleteCliente(long id) {
        clienteRepository.deleteById(id);
    }

    @Override
    public List<ClienteDto> findAllCliente() {
        List<Cliente> clientes = clienteRepository.findAll();
        return clientes.stream().map(cliente -> mapToClienteDto(cliente)).collect(Collectors.toList());
    }
}
