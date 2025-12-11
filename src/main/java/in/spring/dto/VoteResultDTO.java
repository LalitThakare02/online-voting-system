package in.spring.dto;

import java.util.List;

import lombok.Data;

@Data
public class VoteResultDTO {

	private Long electionId;
	private String electionTitle;
	private List<CandidateResultDTO> results;
}
