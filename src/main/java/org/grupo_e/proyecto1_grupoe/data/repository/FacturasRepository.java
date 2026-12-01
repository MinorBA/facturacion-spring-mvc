package org.grupo_e.proyecto1_grupoe.data.repository;

import org.grupo_e.proyecto1_grupoe.logic.models.Factura;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FacturasRepository extends JpaRepository<Factura, Long> {
    java.util.List<Factura> findByProvedorId(long provedorId);
}
