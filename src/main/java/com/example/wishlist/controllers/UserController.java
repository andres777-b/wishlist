package com.example.wishlist.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.wishlist.dto.HttpGlobalResponseDTO;
import com.example.wishlist.dto.MessageResponseDTO;
import com.example.wishlist.dto.UserRequestDTO;
import com.example.wishlist.dto.UserResponseDTO;
import com.example.wishlist.service.UserService;

import lombok.RequiredArgsConstructor;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService service;

    /**
     * Crear un usuario
     */
    @PostMapping
    public HttpGlobalResponseDTO<UserResponseDTO> create(@RequestBody UserRequestDTO request) {

        return HttpGlobalResponseDTO.<UserResponseDTO>builder().success(true)
        .message("Usuario creado correctamente")
        .data(service.create(request))
        .build();
    }

    /**
     * Listar usuarios.
     */
    @GetMapping
    public HttpGlobalResponseDTO<List<UserResponseDTO>> findAll() {

        return HttpGlobalResponseDTO.<List<UserResponseDTO>>builder()
                .success(true)
                .message("Lista de usuarios")
                .data(service.findAll())
                .build();
    }

    /**
     * Buscar usuario por ID.
     */
    @GetMapping("/{id}")
    public HttpGlobalResponseDTO<UserResponseDTO> findById(
            @PathVariable Long id
    ) {

        return HttpGlobalResponseDTO.<UserResponseDTO>builder()
                .success(true)
                .message("Usuario encontrado")
                .data(service.findById(id))
                .build();
    }

    /**
     * Actualizar usuario.
     */
    @PutMapping("/{id}")
    public HttpGlobalResponseDTO<UserResponseDTO> update(
            @PathVariable Long id,
            @RequestBody UserRequestDTO request
    ) {

        return HttpGlobalResponseDTO.<UserResponseDTO>builder()
                .success(true)
                .message("Usuario actualizado")
                .data(service.update(id, request))
                .build();
    }

    /**
     * Eliminar usuario.
     */
    @DeleteMapping("/{id}")
    public HttpGlobalResponseDTO<MessageResponseDTO> delete(
            @PathVariable Long id
    ) {

        service.delete(id);

        return HttpGlobalResponseDTO.<MessageResponseDTO>builder()
                .success(true)
                .message("Usuario eliminado")
                .data(
                        MessageResponseDTO.builder()
                                .message("El usuario fue eliminado correctamente")
                                .build()
                )
                .build();
    }

}
