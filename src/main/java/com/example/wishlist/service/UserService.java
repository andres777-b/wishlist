package com.example.wishlist.service;

import java.util.List;

import com.example.wishlist.dto.UserRequestDTO;
import com.example.wishlist.dto.UserResponseDTO;

public interface UserService {

    UserResponseDTO create(UserRequestDTO request);

    List<UserResponseDTO> findAll();

    UserResponseDTO findById(Long id);

    UserResponseDTO update(Long id, UserRequestDTO request);

    void delete(Long id);

}
