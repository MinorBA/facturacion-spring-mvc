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
@Table(name = "provedores")
public class Provedor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private long cedula;
    private String nombre;
    private String telefono;
    private String direccion;
    private String email;
    // List<Productos>
    // List<ActividadComercial>
    // List<Clientes>
    // List<Facturas>

}
