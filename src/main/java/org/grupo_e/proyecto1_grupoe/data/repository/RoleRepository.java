package org.grupo_e.proyecto1_grupoe.data.repository;

import org.grupo_e.proyecto1_grupoe.logic.models.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Role findByName(String name);

}
