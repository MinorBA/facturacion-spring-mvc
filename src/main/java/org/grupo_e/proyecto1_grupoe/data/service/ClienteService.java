package org.grupo_e.proyecto1_grupoe.data.service;

import org.grupo_e.proyecto1_grupoe.data.dto.ClienteDto;
import org.grupo_e.proyecto1_grupoe.logic.models.Cliente;

import java.util.List;

public interface ClienteService {
    ClienteDto findClienteById(long id);
    void saveCliente(Long provedorId, ClienteDto clienteDto);
    void updateCliente(ClienteDto clienteDto);
    void deleteCliente(long id);
    List<ClienteDto> findAllCliente();
}
