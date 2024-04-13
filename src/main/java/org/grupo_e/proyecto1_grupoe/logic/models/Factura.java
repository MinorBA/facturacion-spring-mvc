package org.grupo_e.proyecto1_grupoe.logic.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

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
    private int cantidad;
    @CreationTimestamp
    private LocalDateTime createdOn;
    
    @ManyToOne
    @JoinColumn(name = "provedor_id", nullable = false)
    private Provedor provedor;

    @ManyToOne
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;
}
