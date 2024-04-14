package org.grupo_e.proyecto1_grupoe.data.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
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
    @NotEmpty(message = "El codigo es obligatorio")
    private String codigo;
    @NotEmpty(message = "El nombre no puede estar vacio")
    private String nombre;
    @NotEmpty(message = "La direccion no puede estar vacia")
    private String descripcion;
    private Provedor provedor;
    @Min(0)
    private Double precio;
}
