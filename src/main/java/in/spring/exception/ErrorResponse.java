package in.spring.exception;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class ErrorResponse {

	private LocalDateTime timestamp;
	private String message;
	private int status;
}
