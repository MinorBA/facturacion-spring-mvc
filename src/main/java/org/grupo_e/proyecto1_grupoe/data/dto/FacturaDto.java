package org.grupo_e.proyecto1_grupoe.data.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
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
    @NotNull(message = "El campo fooId no puede estar vacío")
    private long numeroFactura;
    private Provedor provedor;
    @NotNull(message = "La lista de productos no puede ser nula")
    private Cliente cliente;
    @NotNull(message = "La lista de productos no puede ser nula")
    private List<Producto> listProductos;

    @CreationTimestamp
    private LocalDateTime createdOn;
}
