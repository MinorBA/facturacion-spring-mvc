package org.grupo_e.proyecto1_grupoe.data.repository;

import org.grupo_e.proyecto1_grupoe.logic.models.Provedor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProvedorRepository extends JpaRepository<Provedor, Long> {
    Optional<Provedor> findByNombre(String nombre);
    Optional<Provedor> findByCedula(Long cedula);

}
