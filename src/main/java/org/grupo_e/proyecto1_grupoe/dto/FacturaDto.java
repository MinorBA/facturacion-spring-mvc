package org.grupo_e.proyecto1_grupoe.dto;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.grupo_e.proyecto1_grupoe.models.Cliente;
import org.grupo_e.proyecto1_grupoe.models.Productos;
import org.grupo_e.proyecto1_grupoe.models.Provedor;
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
    private long numeroFactura;
    private Provedor provedor;
    private Cliente cliente;
    private List<Productos> listProductos;
    private int cantidad;

    @CreationTimestamp
    private LocalDateTime createdOn;
}
