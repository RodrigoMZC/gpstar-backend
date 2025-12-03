package com.rmr.controller;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rmr.model.dto.request.RegisterRequest;
import com.rmr.model.entity.Role;
import com.rmr.model.entity.User;
import com.rmr.repository.RoleRepository;
import com.rmr.service.UserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;
    private final RoleRepository roleRepository; // Necesario para mapear String -> Role Entity

    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUserById(id));
    }

    @PostMapping
    public ResponseEntity<User> createUser(@Valid @RequestBody RegisterRequest request) {
        // 1. Mapeo manual de DTO a Entidad (idealmente usarías MapStruct o un Mapper)
        User user = User.builder()
                .username(request.getUsername())
                .password(request.getPassword()) // Recordatorio: Aquí iría la encriptación
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .phoneNumber(request.getPhoneNumber())
                .licenseNumber(request.getLicenseNumber())
                .isActive(true)
                .build();

        // 2. Asignar Roles
        Set<Role> roles = new HashSet<>();
        if (request.getRoles() != null) {
            request.getRoles().forEach(roleName -> {
                roleRepository.findByName(roleName).ifPresent(roles::add);
            });
        }
        user.setRole(roles);

        // 3. Guardar
        return new ResponseEntity<>(userService.createUser(user), HttpStatus.CREATED);
    }
}
