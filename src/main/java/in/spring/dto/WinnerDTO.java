package in.spring.dto;

import lombok.Data;

@Data
public class WinnerDTO {

	private Long candidateId;
	private String candidateName;
	private int totalVotes;
	private String electionTitle;
}
