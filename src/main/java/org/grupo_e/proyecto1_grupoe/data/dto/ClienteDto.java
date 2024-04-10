package org.grupo_e.proyecto1_grupoe.data.dto;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.grupo_e.proyecto1_grupoe.logic.models.Provedor;

// POR TERMINAR
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClienteDto {
    private long id;
    private long cedula;
    private String nombre;
    private String telefono;
    private String direccion;
    private String email;
    private Provedor provedor;
}
