package in.spring.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.spring.dto.CandidateRequestDTO;
import in.spring.dto.CandidateResponseDTO;
import in.spring.service.CandidateService;

@RestController
@RequestMapping("/candidates")
public class CandidateController {

	@Autowired
	private CandidateService candidateService;
	
	@PostMapping
	public CandidateResponseDTO addCandidate(@RequestBody CandidateRequestDTO dto) {
		return candidateService.addCandidate(dto);
	}
}
