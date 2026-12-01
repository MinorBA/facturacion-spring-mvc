package org.grupo_e.proyecto1_grupoe.data.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Email;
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
public class ClienteDto {
    private long id;
    @Min(value = 100000000L, message = "La cédula debe tener exactamente 9 dígitos")
    @Max(value = 999999999L, message = "La cédula debe tener exactamente 9 dígitos")
    private long cedula;
    @NotEmpty(message = "El nombre no puede estar vacio")
    private String nombre;
    private String telefono;
    @NotEmpty(message = "La direccion no puede estar vacia")
    private String direccion;
    @NotEmpty(message = "El email no puede estar vacio")
    @Email(message = "La dirección de correo no es válida")
    private String email;
    private Provedor provedor;
}
