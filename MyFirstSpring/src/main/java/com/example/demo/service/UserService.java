package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.UserDTO;
import com.example.demo.entity.UserEntity;
import com.example.demo.repository.UserRepository;

@Service
public class UserService {
	@Autowired
	private UserRepository userRepository;

	public UserDTO getUserById(Long id) {
		UserEntity entity = userRepository.findById(id).orElseThrow(() -> new RuntimeException("使用者不存在"));

		// 將 Entity 轉換為DTO
		return new UserDTO(entity.getId(), entity.getName(), entity.getEmail(), entity.getStatus());
	}
}
