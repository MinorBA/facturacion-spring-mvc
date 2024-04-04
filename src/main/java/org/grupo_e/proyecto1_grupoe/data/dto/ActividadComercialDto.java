package org.grupo_e.proyecto1_grupoe.data.dto;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

// POR TERMINAR

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ActividadComercialDto {
    private long id;
    private String nombre;
    private String descripcion;
}
