package in.spring.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.spring.dto.LoginRequestDTO;
import in.spring.dto.LoginResponseDTO;
import in.spring.dto.UserRequestDTO;
import in.spring.dto.UserResponseDTO;


import in.spring.service.AuthService;

@RestController
@RequestMapping("/auth")
public class AuthController {

	@Autowired
	private final AuthService authService;
	public AuthController(AuthService authService) {
		this.authService=authService;
	}
	
	@PostMapping("/register")
	public UserResponseDTO register(@RequestBody UserRequestDTO dto) {
		return authService.register(dto);
	}
	
	@PostMapping("/login")
	public LoginResponseDTO login(@RequestBody LoginRequestDTO dto) {
		return authService.login(dto);
	}
}
