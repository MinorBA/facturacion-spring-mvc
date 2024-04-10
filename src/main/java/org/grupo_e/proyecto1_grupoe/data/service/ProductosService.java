package org.grupo_e.proyecto1_grupoe.data.service;

import org.grupo_e.proyecto1_grupoe.data.dto.ProductosDto;
import org.grupo_e.proyecto1_grupoe.logic.models.Productos;

import java.util.List;

public interface ProductosService {
    ProductosDto findProductosById(long id);
    Productos saveProductos(long provedorId, ProductosDto productosDto);
    void updateProductos(ProductosDto productosDto);
    void deleteProductos(long id);
    List<ProductosDto> findAllProductos();
}
