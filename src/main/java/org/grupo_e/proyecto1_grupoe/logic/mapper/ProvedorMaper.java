package org.grupo_e.proyecto1_grupoe.logic.mapper;

import org.grupo_e.proyecto1_grupoe.data.dto.ProvedorDto;
import org.grupo_e.proyecto1_grupoe.logic.models.Provedor;


public class ProvedorMaper {

    public static Provedor  mapToProvedor(ProvedorDto provedorDto){
        return Provedor.builder()
                .id(provedorDto.getId())
                .cedula(provedorDto.getCedula())
                .nombre(provedorDto.getNombre())
                .telefono(provedorDto.getTelefono())
                .direccion(provedorDto.getDireccion())
                .email(provedorDto.getEmail())
                .actividadComercial(provedorDto.getActividadComercial())
                .productosList(provedorDto.getProductosList())
                .clientesList(provedorDto.getClientesList())
                .facturasList(provedorDto.getFacturasList())
                .build();
    }

    public static ProvedorDto mapToProvedorDto(Provedor provedor){
        return ProvedorDto.builder()
                .id(provedor.getId())
                .cedula(provedor.getCedula())
                .nombre(provedor.getNombre())
                .telefono(provedor.getTelefono())
                .direccion(provedor.getDireccion())
                .email(provedor.getEmail())
                .actividadComercial(provedor.getActividadComercial())
                .productosList(provedor.getProductosList())
                .clientesList(provedor.getClientesList())
                .facturasList(provedor.getFacturasList())
                .build();
    }
}
