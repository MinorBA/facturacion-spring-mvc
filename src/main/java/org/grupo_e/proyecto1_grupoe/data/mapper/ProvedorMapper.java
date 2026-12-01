package org.grupo_e.proyecto1_grupoe.data.mapper;

import org.grupo_e.proyecto1_grupoe.data.dto.ProvedorDto;
import org.grupo_e.proyecto1_grupoe.logic.models.Provedor;

public class ProvedorMapper {
    public static ProvedorDto maptoProvedorDto(Provedor provedor) {
        ProvedorDto provedorDto = ProvedorDto.builder()
                .id(provedor.getId())
                .cedula(provedor.getCedula())
                .nombre(provedor.getNombre())
                .direccion(provedor.getDireccion())
                .telefono(provedor.getTelefono())
                .email(provedor.getEmail())
                .createdBy(provedor.getCreatedBy())
                .actividadComercial(provedor.getActividadComercial())
                .productoList(provedor.getProductoList())
                .clientesList(provedor.getClientesList())
                .facturasList(provedor.getFacturasList())
                .build();
        return provedorDto;
    }
    public static Provedor maptoProvedor(ProvedorDto provedorDto) {
        Provedor provedor = Provedor.builder()
                .id(provedorDto.getId())
                .cedula(provedorDto.getCedula())
                .nombre(provedorDto.getNombre())
                .direccion(provedorDto.getDireccion())
                .telefono(provedorDto.getTelefono())
                .email(provedorDto.getEmail())
                .createdBy(provedorDto.getCreatedBy())
                .actividadComercial(provedorDto.getActividadComercial())
                .productoList(provedorDto.getProductoList())
                .clientesList(provedorDto.getClientesList())
                .facturasList(provedorDto.getFacturasList())
                .build();
        return provedor;
    }
}
