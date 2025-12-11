package in.spring.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import in.spring.dto.LoginRequestDTO;
import in.spring.dto.LoginResponseDTO;
import in.spring.dto.UserRequestDTO;
import in.spring.dto.UserResponseDTO;
import in.spring.entity.User;

import in.spring.repo.UserRepository;
import in.spring.security.JwtUtil;

@Service
public class AuthService {

	@Autowired
	private PasswordEncoder passwordEncoder;
	private UserRepository userRepo;
	
	private JwtUtil jwtUtil;
	
	private AuthenticationManager authenticationManager;

	public AuthService(AuthenticationManager authenticationManager, JwtUtil jwtUtil, UserRepository userRepo) {
		this.authenticationManager=authenticationManager;
		this.jwtUtil=jwtUtil;
		this.userRepo=userRepo;
	}
	
	public UserResponseDTO register(UserRequestDTO dto) {
		User existing = userRepo.findByEmail(dto.getEmail());
		if(existing != null) {
			throw new RuntimeException("Email already exists");
		}
		User user = new User();
		user.setFullName(dto.getFullName());
		user.setEmail(dto.getEmail());
		user.setPassword(passwordEncoder.encode(dto.getPassword()));
		user.setRole(dto.getRole());
		
		User saved = userRepo.save(user);
		
		UserResponseDTO res = new UserResponseDTO();
		res.setId(saved.getId());
		res.setFullName(saved.getFullName());
		res.setEmail(saved.getEmail());
		res.setRole(saved.getRole());
		return res;
	}
	
	public LoginResponseDTO login(LoginRequestDTO dto) {
		Authentication authRequest = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(dto.getEmail(), dto.getPassword()));
		
		
		User user = userRepo.findByEmail(dto.getEmail());
		
		String token = jwtUtil.generateToken(user.getEmail(), user.getRole());
		
		LoginResponseDTO res = new LoginResponseDTO();
		res.setToken(token);
		res.setFullName(user.getFullName());
		res.setRole(user.getRole());
		res.setId(user.getId());
		res.setEmail(user.getEmail());
		res.setMessage("login successfully");
		
		return res;
	}
}
