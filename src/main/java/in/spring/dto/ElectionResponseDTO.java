package in.spring.dto;

import lombok.Data;

@Data
public class ElectionResponseDTO {

	private Long id;
	private String title;
	private String description;
	private String status;
}
