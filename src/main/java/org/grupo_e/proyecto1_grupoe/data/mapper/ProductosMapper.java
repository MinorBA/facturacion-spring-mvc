package org.grupo_e.proyecto1_grupoe.data.mapper;

import org.grupo_e.proyecto1_grupoe.data.dto.ProductosDto;
import org.grupo_e.proyecto1_grupoe.logic.models.Productos;

public class ProductosMapper {
    public static ProductosDto mapToProductosDto(Productos productos){
        ProductosDto productosDto = ProductosDto.builder()
                .id(productos.getId())
                .codigo(productos.getCodigo())
                .nombre(productos.getNombre())
                .descripcion(productos.getDescripcion())
                .build();
        return productosDto;
    }

    public static Productos mapToProductos(ProductosDto productosDto){
        Productos productos = Productos.builder()
                .id(productosDto.getId())
                .codigo(productosDto.getCodigo())
                .nombre(productosDto.getNombre())
                .descripcion(productosDto.getDescripcion())
                .build();
        return productos;
    }

}
