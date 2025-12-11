package in.spring.dto;

import lombok.Data;

@Data
public class VoteRequestDTO {

	private Long electionId;
	private Long candidateId;
	private Long voterId;
}
