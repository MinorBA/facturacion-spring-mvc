package org.grupo_e.proyecto1_grupoe.data.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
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
    @Column(unique = true)
    private String codigo;
    @NotEmpty(message = "El nombre no puede estar vacio")
    private String nombre;
    @NotEmpty(message = "La direccion no puede estar vacia")
    private String descripcion;
    private Provedor provedor;
    @NotNull(message = "El precio es obligatorio y debe contener dígitos numéricos")
    @Min(value = 0, message = "El precio debe ser positivo")
    private Double precio;
    @Min(value = 0, message = "La cantidad debe ser positiva")
    private int cantiad;
}
