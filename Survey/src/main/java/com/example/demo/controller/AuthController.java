package com.example.demo.controller;

import com.example.demo.dto.LoginDTO;
import com.example.demo.dto.LoginResponseDTO;
import com.example.demo.dto.RegisterDTO;
import com.example.demo.service.AuthService;
import com.example.demo.vo.AppResponse;
import com.example.demo.vo.RspCode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:4200", allowCredentials = "true")
public class AuthController {

    @Autowired
    private AuthService authService;

    // 註冊
    @PostMapping("/register")
    public AppResponse<LoginResponseDTO> register(@RequestBody RegisterDTO registerDTO) {
        try {
            String token = authService.register(registerDTO);
            return AppResponse.success(new LoginResponseDTO(token));
        } catch (RuntimeException e) {
            return AppResponse.error(RspCode.DUPLICATE_ERROR, e.getMessage());
        } catch (Exception e) {
            return AppResponse.error(RspCode.INTERNAL_SERVER_ERROR, "註冊失敗");
        }
    }

    // 登入
    @PostMapping("/login")
    public AppResponse<LoginResponseDTO> login(@RequestBody LoginDTO loginDTO) {
        try {
            String token = authService.login(loginDTO);
            return AppResponse.success(new LoginResponseDTO(token));
        } catch (Exception e) {
            return AppResponse.error(RspCode.UNAUTHORIZED, "帳號或密碼錯誤");
        }
    }
}