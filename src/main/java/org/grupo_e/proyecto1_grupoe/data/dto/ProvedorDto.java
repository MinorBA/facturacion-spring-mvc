package org.grupo_e.proyecto1_grupoe.data.dto;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.grupo_e.proyecto1_grupoe.logic.models.Cliente;
import org.grupo_e.proyecto1_grupoe.logic.models.Factura;
import org.grupo_e.proyecto1_grupoe.logic.models.Productos;
import org.grupo_e.proyecto1_grupoe.logic.models.UserEntity;

import java.util.ArrayList;
import java.util.List;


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
    private String actividadComercial;
    private UserEntity createdBy;
    private List<Productos> productosList = new ArrayList<>();
    private List<Cliente> clientesList = new ArrayList<>();
    private List<Factura> facturasList = new ArrayList<>();
}
