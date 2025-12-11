package in.spring.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.spring.dto.CandidateRequestDTO;
import in.spring.dto.CandidateResponseDTO;
import in.spring.dto.ElectionResponseDTO;
import in.spring.entity.Candidate;
import in.spring.entity.Election;
import in.spring.repo.CandidateRepository;
import in.spring.repo.ElectionRepository;

@Service
public class CandidateService {

	@Autowired
	private CandidateRepository candidateRepo;
	
	@Autowired
	private ElectionRepository electionRepo;
	
	public CandidateResponseDTO addCandidate(CandidateRequestDTO dto) {
		
		Election election = electionRepo.findById(dto.getElectionId()).orElse(null);
		if(election==null) {
			throw new RuntimeException("Election not found");
		}
		
		Candidate candidate = new Candidate();
		candidate.setName(dto.getName());
		candidate.setElection(election);
		
		Candidate saved = candidateRepo.save(candidate);
		
		CandidateResponseDTO res = new CandidateResponseDTO();
		res.setId(saved.getId());
		res.setName(saved.getName());
		
		ElectionResponseDTO er = new ElectionResponseDTO();
		er.setId(election.getId());
		er.setTitle(election.getTitle());
		er.setDescription(election.getDescription());
		er.setStatus(election.getStatus());
		
		res.setElection(er);
		return res;
	}
}
