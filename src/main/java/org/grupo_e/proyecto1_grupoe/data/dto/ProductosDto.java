package org.grupo_e.proyecto1_grupoe.data.dto;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.grupo_e.proyecto1_grupoe.logic.models.Provedor;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductosDto {
    private long id;
    private String codigo;
    private String nombre;
    private String descripcion;
    private Provedor provedor;
    private Double precio;
}
