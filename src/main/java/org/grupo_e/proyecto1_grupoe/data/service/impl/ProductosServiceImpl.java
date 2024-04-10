package org.grupo_e.proyecto1_grupoe.data.service.impl;

import org.grupo_e.proyecto1_grupoe.data.dto.ProductosDto;
import org.grupo_e.proyecto1_grupoe.data.repository.ProductosRepository;
import org.grupo_e.proyecto1_grupoe.data.repository.ProvedorRepository;
import org.grupo_e.proyecto1_grupoe.data.service.ProductosService;
import org.grupo_e.proyecto1_grupoe.logic.models.Productos;
import org.grupo_e.proyecto1_grupoe.logic.models.Provedor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

import static org.grupo_e.proyecto1_grupoe.data.mapper.ProductosMapper.mapToProductos;
import static org.grupo_e.proyecto1_grupoe.data.mapper.ProductosMapper.mapToProductosDto;

@Service
public class ProductosServiceImpl implements ProductosService {
    private ProductosRepository productosRepository;
    private ProvedorRepository provedorRepository;

    @Autowired
    public ProductosServiceImpl(ProductosRepository productosRepository, ProvedorRepository provedorRepository) {
        this.productosRepository = productosRepository;
        this.provedorRepository = provedorRepository;
    }

    @Override
    public ProductosDto findProductosById(long id) {
        Productos productos = productosRepository.findById(id).get();
        return mapToProductosDto(productos);
    }

    @Override
    public Productos saveProductos(long provedorId, ProductosDto productosDto) {
        Provedor provedor = provedorRepository.findById(provedorId).get();
        Productos productos = mapToProductos(productosDto);
        productos.setProvedor(provedor);
        return productosRepository.save(productos);
    }

    @Override
    public void updateProductos(ProductosDto productosDto) {
        Productos productos = mapToProductos(productosDto);
        productosRepository.save(productos);
    }

    @Override
    public void deleteProductos(long id) {
        productosRepository.deleteById(id);
    }

    @Override
    public List<ProductosDto> findAllProductos() {
        List<Productos> productos = productosRepository.findAll();
        return productos.stream().map(productos1 -> mapToProductosDto(productos1)).collect(Collectors.toList());
    }
}
