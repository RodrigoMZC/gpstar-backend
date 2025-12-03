package com.rmr.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rmr.model.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // Spring implementa esto automáticamente basado en el nombre del método
    Optional<User> findByUsername(String username);

    // Para validar que no se repitan correos al registrarse
    Boolean existsByUsername(String username);

    Boolean existsByEmail(String email);
}
