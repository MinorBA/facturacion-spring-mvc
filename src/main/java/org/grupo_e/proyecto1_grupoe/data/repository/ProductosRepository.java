package org.grupo_e.proyecto1_grupoe.data.repository;

import org.grupo_e.proyecto1_grupoe.logic.models.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductosRepository extends JpaRepository<Producto, Long> {
}
