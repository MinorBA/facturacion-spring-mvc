package org.grupo_e.proyecto1_grupoe.data.dto;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


// POR TERMINAR!!!
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProvedorDto {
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
