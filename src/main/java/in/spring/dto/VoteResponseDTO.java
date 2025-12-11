package in.spring.dto;

import lombok.Data;

@Data
public class VoteResponseDTO {

	private Long id;
	private Long electionId;
	private Long candidateId;
	private Long voterId;
	private String message;
}
