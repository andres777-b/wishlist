package com.example.wishlist.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.wishlist.dto.UserRequestDTO;
import com.example.wishlist.dto.UserResponseDTO;
import com.example.wishlist.entity.User;
import com.example.wishlist.exceptions.ResourceNotFoundException;
import com.example.wishlist.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository repository;

    @Override
    public UserResponseDTO create(UserRequestDTO request) {

        User user = User.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .password(request.getPassword())
                .role(request.getRole())
                .createdAt(LocalDate.now())
                .build();

                repository.save(user);

                return mapToResponse(user);
    }

    @Override
    public List<UserResponseDTO> findAll() {

        return repository.findAll()
        .stream()
        .map(this::mapToResponse)
        .toList();
    }

    @Override
    public UserResponseDTO findById(Long id) {

        User user = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado"));

        return mapToResponse(user);
    }

    @Override
    public UserResponseDTO update(Long id, UserRequestDTO request) {

        User user = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado"));

        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setRole(request.getRole());

        repository.save(user);

        return mapToResponse(user);
    }

    @Override
    public void delete(Long id) {

        User user = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado"));

        repository.delete(user);
    }

    /**
     * Convierte entidad a DTO
     */
    private UserResponseDTO mapToResponse(User user) {

        return UserResponseDTO.builder()
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .role(user.getRole())
                .build();
    }

}
