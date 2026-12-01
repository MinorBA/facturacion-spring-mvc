package org.grupo_e.proyecto1_grupoe.data.mapper;

import org.grupo_e.proyecto1_grupoe.data.dto.ClienteDto;
import org.grupo_e.proyecto1_grupoe.logic.models.Cliente;

public class ClienteMapper {
    public static ClienteDto mapToClienteDto(Cliente cliente) {
        ClienteDto clienteDto = ClienteDto.builder()
                .id(cliente.getId())
                .cedula(cliente.getCedula())
                .nombre(cliente.getNombre())
                .telefono(cliente.getTelefono())
                .direccion(cliente.getDireccion())
                .email(cliente.getEmail())
                .provedor(cliente.getProvedor())
                .build();
        return clienteDto;
    }
    public static Cliente mapToCliente(ClienteDto clienteDto) {
        Cliente cliente = Cliente.builder()
                .id(clienteDto.getId())
                .cedula(clienteDto.getCedula())
                .nombre(clienteDto.getNombre())
                .telefono(clienteDto.getTelefono())
                .direccion(clienteDto.getDireccion())
                .email(clienteDto.getEmail())
                .provedor(clienteDto.getProvedor())
                .build();
        return cliente;
    }
}
