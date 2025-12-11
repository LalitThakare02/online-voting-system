package in.spring.dto;

import lombok.Data;

@Data
public class CandidateResponseDTO {

	private Long id;
	private String name;
	private ElectionResponseDTO election;
}
