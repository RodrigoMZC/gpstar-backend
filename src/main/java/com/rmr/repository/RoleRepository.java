package com.rmr.repository;


import com.rmr.model.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Integer> {
    // Método necesario para asignar roles al registrar usuarios
    // Ejemplo: roleRepository.findByName("ROLE_DRIVER");
    Optional<Role> findByName(String name);
}
