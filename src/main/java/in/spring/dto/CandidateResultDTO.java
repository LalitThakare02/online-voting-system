package in.spring.dto;

import lombok.Data;

@Data
public class CandidateResultDTO {

	private Long candidateId;
	private String candidateName;
	private int totalVotes;
}
