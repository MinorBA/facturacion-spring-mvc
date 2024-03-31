package org.grupo_e.proyecto1_grupoe.dto.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.grupo_e.proyecto1_grupoe.dto.ClienteDto;
import org.grupo_e.proyecto1_grupoe.dto.ProductosDto;
import org.grupo_e.proyecto1_grupoe.models.Provedor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FacturaDto {
    private long id;
    private long numeroFactura;
    private Provedor provedor;
    private ClienteDto cliente;
    private List<ProductosDto> listProductos;
    private int cantidad;

    @CreationTimestamp
    private LocalDateTime createdOn;
}
