package org.grupo_e.proyecto1_grupoe.data.service.impl;

import org.grupo_e.proyecto1_grupoe.data.dto.FacturaDto;
import org.grupo_e.proyecto1_grupoe.data.repository.ClienteRepository;
import org.grupo_e.proyecto1_grupoe.data.repository.FacturasRepository;
import org.grupo_e.proyecto1_grupoe.data.repository.ProvedorRepository;
import org.grupo_e.proyecto1_grupoe.data.service.FacturaService;
import org.grupo_e.proyecto1_grupoe.logic.models.Cliente;
import org.grupo_e.proyecto1_grupoe.logic.models.Factura;
import org.grupo_e.proyecto1_grupoe.logic.models.Productos;
import org.grupo_e.proyecto1_grupoe.logic.models.Provedor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

import static org.grupo_e.proyecto1_grupoe.data.mapper.FacturaMapper.mapToFactura;
import static org.grupo_e.proyecto1_grupoe.data.mapper.FacturaMapper.mapToFacturaDto;

@Service
public class FacturaServiceImpl implements FacturaService {
    private FacturasRepository facturasRepository;
    private ProvedorRepository provedorRepository;
    private ClienteRepository clienteRepository;

    @Autowired
    public FacturaServiceImpl(FacturasRepository facturasRepository, ProvedorRepository provedorRepository, ClienteRepository clienteRepository) {
        this.facturasRepository = facturasRepository;
        this.provedorRepository = provedorRepository;
        this.clienteRepository = clienteRepository;
    }

    @Override
    public FacturaDto findFacturaById(long id) {
        Factura factura = facturasRepository.findById(id).get();
        return mapToFacturaDto(factura);
    }

    @Override
    public Factura saveFactura(long provedorId, long clienteId, FacturaDto facturaDto) {
        Provedor provedor = provedorRepository.findById(provedorId).get();
        Cliente cliente = clienteRepository.findById(clienteId).get();
        Factura factura = mapToFactura(facturaDto);
        factura.setProvedor(provedor);
        factura.setCliente(cliente);
        return facturasRepository.save(factura);
    }

    @Override
    public void updateFactura(FacturaDto facturaDto) {
        Factura factura = mapToFactura(facturaDto);
        facturasRepository.save(factura);
    }

    @Override
    public void deleteFactura(long id) {
        provedorRepository.deleteById(id);
    }

    @Override
    public List<FacturaDto> findAllFactura() {
        List<Factura> facturas = facturasRepository.findAll();
        return facturas.stream().map(factura -> mapToFacturaDto(factura)).collect(Collectors.toList());
    }
}
