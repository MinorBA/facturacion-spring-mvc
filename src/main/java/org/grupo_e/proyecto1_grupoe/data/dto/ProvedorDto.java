package org.grupo_e.proyecto1_grupoe.data.dto;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.grupo_e.proyecto1_grupoe.logic.models.Cliente;
import org.grupo_e.proyecto1_grupoe.logic.models.Factura;
import org.grupo_e.proyecto1_grupoe.logic.models.Producto;
import org.grupo_e.proyecto1_grupoe.logic.models.UserEntity;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProvedorDto {
    private long id;
    @Digits(integer = 12, fraction = 0, message = "La cedula debe tener entre 1 y 12 dígitos")
    private long cedula;
    @NotEmpty(message = "El nombre no puede estar vacio")
    private String nombre;
    private String telefono;
    @NotEmpty(message = "La direccion no puede ser vacia")
    private String direccion;
    @NotEmpty(message = "El email no puede estar vacio")
    @Email(message = "La dirección de correo no es válida")
    private String email;
    private String actividadComercial;
    private UserEntity createdBy;
    private List<Producto> productoList = new ArrayList<>();
    private List<Cliente> clientesList = new ArrayList<>();
    private List<Factura> facturasList = new ArrayList<>();
}
