package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.UserDTO;
import com.example.demo.service.UserService;
import com.example.demo.vo.UserVO;

@RestController
@RequestMapping("/api/users")
public class UserController {
	@Autowired
	private UserService userService;
	@GetMapping("/{id}")
	public ResponseEntity<UserVO> getUser(@PathVariable Long id){
		// 1.從 Service 拿到 DTO
		UserDTO dto = userService.getUserById(id);
		
		// 2.將 DTO 轉換為前端需要的 VO 格式
		UserVO vo = new UserVO(dto.username(),dto.email(),dto.status() == 1? "帳號啟用中":"帳號已停用");
		return ResponseEntity.ok(vo);
	}
}
