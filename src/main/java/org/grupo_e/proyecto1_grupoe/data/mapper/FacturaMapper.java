package org.grupo_e.proyecto1_grupoe.data.mapper;

import org.grupo_e.proyecto1_grupoe.data.dto.FacturaDto;
import org.grupo_e.proyecto1_grupoe.logic.models.Factura;

public class FacturaMapper {
    public static FacturaDto mapToFacturaDto(Factura factura){
        FacturaDto facturaDto = FacturaDto.builder()
                .id(factura.getId())
                .numeroFactura(factura.getNumeroFactura())
                .provedor(factura.getProvedor())
                .cliente(factura.getCliente())
                .cantidad(factura.getCantidad())
                .createdOn(factura.getCreatedOn())
                .build();
        return facturaDto;
    }

    public static Factura mapToFactura(FacturaDto facturaDto){
        Factura factura = Factura.builder()
                .id(facturaDto.getId())
                .numeroFactura(facturaDto.getNumeroFactura())
                .provedor(facturaDto.getProvedor())
                .cliente(facturaDto.getCliente())
                .cantidad(facturaDto.getCantidad())
                .createdOn(facturaDto.getCreatedOn())
                .build();
        return factura;
    }
}
