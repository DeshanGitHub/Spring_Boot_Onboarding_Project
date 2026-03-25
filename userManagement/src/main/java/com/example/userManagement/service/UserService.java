package com.example.userManagement.service;

import com.example.userManagement.dto.UserDTO;

import java.util.List;

public interface UserService {
    List<UserDTO> getAllUsers();

    UserDTO addUser(UserDTO userDTO);

    UserDTO updateUser(UserDTO userDTO);

    String deleteUser(Integer id);

    UserDTO getUserById(Integer id);
}
