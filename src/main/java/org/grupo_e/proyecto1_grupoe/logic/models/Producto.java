package org.grupo_e.proyecto1_grupoe.logic.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "productos")
public class Producto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String codigo;
    private String nombre;
    private String descripcion;
    private Double precio;
    private int cantidad;
    @ManyToOne
    @JoinColumn(name = "provedor_id", nullable = false)
    private Provedor provedor;
}
