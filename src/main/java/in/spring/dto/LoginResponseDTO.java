package in.spring.dto;

import lombok.Data;

@Data
public class LoginResponseDTO {

	private Long id;
	private String token;
	private String fullName;
	private String email;
	private String role;
	private String message;
}
