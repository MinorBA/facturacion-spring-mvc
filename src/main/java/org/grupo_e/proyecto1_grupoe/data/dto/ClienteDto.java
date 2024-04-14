package org.grupo_e.proyecto1_grupoe.data.dto;

import jakarta.validation.constraints.Digits;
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
    @Digits(integer = 12, fraction = 0, message = "La cedula debe tener entre 1 y 12 dígitos")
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
