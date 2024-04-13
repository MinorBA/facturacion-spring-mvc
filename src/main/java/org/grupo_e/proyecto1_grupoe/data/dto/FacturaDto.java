package org.grupo_e.proyecto1_grupoe.data.dto;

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
    private long numeroFactura;
    private Provedor provedor;
    private Cliente cliente;
    private List<Producto> listProductos;
    private int cantidad;

    @CreationTimestamp
    private LocalDateTime createdOn;

    public Double total(){
        double total = 0.0;
        for (Producto listProducto : listProductos)
            total += listProducto.getPrecio();
        return total;
    }
}
