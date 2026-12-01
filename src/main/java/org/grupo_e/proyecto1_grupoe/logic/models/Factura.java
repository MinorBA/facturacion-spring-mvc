package org.grupo_e.proyecto1_grupoe.logic.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.List;

// POR TERMINAR!!!!!!!

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "facturas")
public class Factura {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private long numeroFactura;
    @CreationTimestamp
    private LocalDateTime createdOn;
    
    @ManyToOne
    @JoinColumn(name = "provedor_id", nullable = false)
    private Provedor provedor;

    @ManyToOne
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;

    public List<Producto> getListProductos() {
        return provedor.getProductoList();
    }

    public Double total(){
        double total = 0.0;
        for (Producto listProducto : getListProductos())
            total += listProducto.getPrecio();
        return total;
    }
}
