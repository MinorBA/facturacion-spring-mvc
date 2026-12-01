package org.grupo_e.proyecto1_grupoe.data.service;

import org.grupo_e.proyecto1_grupoe.data.dto.FacturaDto;
import org.grupo_e.proyecto1_grupoe.logic.models.Factura;

import java.util.List;

public interface FacturaService {
    FacturaDto findFacturaById(long id);
    Factura saveFactura(FacturaDto facturaDto);
    void updateFactura(FacturaDto facturaDto);
    void deleteFactura(long id);
    List<FacturaDto> findAllFactura();
    List<FacturaDto> findFacturasByProvedor(long provedorId);
}