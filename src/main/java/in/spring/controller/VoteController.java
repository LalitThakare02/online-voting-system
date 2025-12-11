package in.spring.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.spring.dto.VoteRequestDTO;
import in.spring.dto.VoteResponseDTO;
import in.spring.dto.VoteResultDTO;
import in.spring.dto.WinnerDTO;
import in.spring.service.VotingService;

@RestController
@RequestMapping("/vote")
public class VoteController {

	@Autowired
	private VotingService votingService;
	
	@PostMapping
	public VoteResponseDTO vote(@RequestBody VoteRequestDTO dto) {
		return votingService.castVote(dto);
	}
	
	@GetMapping("/results/{electionId}")
	public VoteResultDTO getResults(@PathVariable Long electionId) {
		return votingService.getResults(electionId);
	}
	
	@GetMapping("/winner/{electionId}")
	public WinnerDTO getWinner(@PathVariable Long electionId) {
		return votingService.getWinner(electionId);
	}
}
