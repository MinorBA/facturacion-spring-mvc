package org.grupo_e.proyecto1_grupoe.data.dto;

import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.grupo_e.proyecto1_grupoe.logic.models.Cliente;
import org.grupo_e.proyecto1_grupoe.logic.models.Producto;
import org.grupo_e.proyecto1_grupoe.logic.models.Provedor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.List;


// POR TERMINAR!!!!
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FacturaDto {
    private long id;
    @NotEmpty(message = "El numero de factura es obligatorio")
    private long numeroFactura;
    private Provedor provedor;
    private Cliente cliente;
    private List<Producto> listProductos;
    private int cantidad;

    @CreationTimestamp
    private LocalDateTime createdOn;

}
