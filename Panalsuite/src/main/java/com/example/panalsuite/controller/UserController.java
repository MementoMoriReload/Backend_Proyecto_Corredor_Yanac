package com.example.panalsuite.controller;

import com.example.panalsuite.DTO.LoginRequestDTO;
import com.example.panalsuite.DTO.RoleUpdateDTO;
import com.example.panalsuite.DTO.UserRequestDTO;
import com.example.panalsuite.DTO.UserResponseDTO;
import com.example.panalsuite.Service.UserService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Tag(name = "Usuarios", description = "Registro y manipulación de Usuarios")
@RequestMapping("/api/v1/user")
public class UserController {
    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @Operation(summary = "Listar Usuarios")
    @GetMapping
    public List<UserResponseDTO> getAllUsers() {

        return service.getAllUsers();
    }   

    @Operation(summary = "Obtener un Usuario por el ID")
    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDTO> getUserById(@PathVariable Long id) {
        UserResponseDTO user = service.getUserById(id);
        return ResponseEntity.ok(user);
    }   

    @Operation(summary = "Registrar un Usuario ID")
    @PostMapping
    public ResponseEntity<UserResponseDTO> saveUser(@Valid @RequestBody UserRequestDTO dto) {
        UserResponseDTO created = service.saveUser(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @Operation(summary = "Actualizar el rol de un Usuario ID")
    @PatchMapping("/{id}/role")
    public ResponseEntity<UserResponseDTO> updateRole(@PathVariable long id, @Valid @RequestBody RoleUpdateDTO dto){
        return ResponseEntity.ok(service.updateRole(id, dto.getRole()));
    }

    @Operation(summary = "Eliminar un Usuario ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        service.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

}
