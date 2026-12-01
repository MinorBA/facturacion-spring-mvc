package org.grupo_e.proyecto1_grupoe.logic.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "provedores")
public class Provedor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private long cedula;
    private String nombre;
    private String telefono;
    private String direccion;
    private String email;
    private String actividadComercial;
    @ManyToOne
    @JoinColumn(name = "created_by", nullable = false)
    private UserEntity createdBy;
    @OneToMany(mappedBy = "provedor", cascade = CascadeType.REMOVE)
    private List<Producto> productoList = new ArrayList<>();
    @OneToMany(mappedBy = "provedor", cascade = CascadeType.REMOVE)
    private List<Cliente> clientesList = new ArrayList<>();
    @OneToMany(mappedBy = "provedor", cascade = CascadeType.REMOVE)
    private List<Factura> facturasList = new ArrayList<>();

}
