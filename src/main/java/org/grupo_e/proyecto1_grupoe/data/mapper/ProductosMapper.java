package org.grupo_e.proyecto1_grupoe.data.mapper;

import org.grupo_e.proyecto1_grupoe.data.dto.ProductosDto;
import org.grupo_e.proyecto1_grupoe.logic.models.Producto;

public class ProductosMapper {
    public static ProductosDto mapToProductosDto(Producto producto){
        ProductosDto productosDto = ProductosDto.builder()
                .id(producto.getId())
                .codigo(producto.getCodigo())
                .nombre(producto.getNombre())
                .descripcion(producto.getDescripcion())
                .precio(producto.getPrecio())
                .provedor(producto.getProvedor())
                .cantiad(producto.getCantidad())
                .build();
        return productosDto;
    }

    public static Producto mapToProductos(ProductosDto productosDto){
        Producto producto = Producto.builder()
                .id(productosDto.getId())
                .codigo(productosDto.getCodigo())
                .nombre(productosDto.getNombre())
                .descripcion(productosDto.getDescripcion())
                .precio(productosDto.getPrecio())
                .provedor(productosDto.getProvedor())
                .cantidad(productosDto.getCantiad())
                .build();
        return producto;
    }

}
