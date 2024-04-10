package org.grupo_e.proyecto1_grupoe.data.service.impl;

import org.grupo_e.proyecto1_grupoe.data.dto.ProductosDto;
import org.grupo_e.proyecto1_grupoe.data.repository.ProductosRepository;
import org.grupo_e.proyecto1_grupoe.data.service.ProductosService;
import org.grupo_e.proyecto1_grupoe.logic.models.Productos;

import java.util.List;

public class ProductosServiceImpl implements ProductosService {
    private ProductosRepository productosRepository;


    @Override
    public ProductosDto findProductosById(long id) {
        return null;
    }

    @Override
    public Productos saveProductos(ProductosDto productosDto) {
        return null;
    }

    @Override
    public void updateProductos(ProductosDto productosDto) {

    }

    @Override
    public void deleteProductos(long id) {

    }

    @Override
    public List<ProductosDto> findAllProductos() {
        return null;
    }
}
