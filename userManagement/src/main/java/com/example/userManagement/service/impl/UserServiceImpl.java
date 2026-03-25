package com.example.userManagement.service.impl;

import com.example.userManagement.dto.UserDTO;
import com.example.userManagement.model.User;
import com.example.userManagement.repo.UserRepo;
import com.example.userManagement.service.UserService;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class UserServiceImpl implements UserService {
	@Autowired
	private UserRepo userRepo;

	@Autowired
	private ModelMapper modelMapper;

	@Override
	public List<UserDTO> getAllUsers() {
		List<User> allUsers = userRepo.findAll();
		return modelMapper.map(allUsers, new TypeToken<List<UserDTO>>() {
		}.getType());
	}

	@Override
	public UserDTO addUser(UserDTO userDTO) {
		User user = modelMapper.map(userDTO, User.class);
		userRepo.save(user);
		return userDTO;
	}

	@Override
	public UserDTO updateUser(UserDTO userDTO) {
		User user = modelMapper.map(userDTO, User.class);
		userRepo.save(user);
		return userDTO;
	}

	@Override
	public String deleteUser(Integer id) {
		userRepo.deleteById(id);
		return "User deleted successfully";
	}

	@Override
	public UserDTO getUserById(Integer id) {
		User user = userRepo.getUserById(id);
		return modelMapper.map(user, UserDTO.class);
	}
}
