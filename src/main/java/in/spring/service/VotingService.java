package in.spring.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.spring.dto.CandidateResultDTO;
import in.spring.dto.VoteRequestDTO;
import in.spring.dto.VoteResponseDTO;
import in.spring.dto.VoteResultDTO;
import in.spring.dto.WinnerDTO;
import in.spring.entity.Candidate;
import in.spring.entity.Election;
import in.spring.entity.User;
import in.spring.entity.Vote;
import in.spring.repo.CandidateRepository;
import in.spring.repo.ElectionRepository;
import in.spring.repo.UserRepository;
import in.spring.repo.VoteRepository;

@Service
public class VotingService {

	@Autowired
	private VoteRepository voteRepo;
	
	@Autowired
	private ElectionRepository electionRepo;
	
	@Autowired
	private CandidateRepository candidateRepo;
	
	@Autowired
	private UserRepository userRepo;
	
	public VoteResponseDTO castVote(VoteRequestDTO dto) {
		
		if(voteRepo.existsByVoterIdAndElectionId(dto.getVoterId(), dto.getElectionId())) {
			VoteResponseDTO res = new VoteResponseDTO();
			res.setMessage("You have already voted in this election!");
			return res;
		}
		
		Election election = electionRepo.findById(dto.getElectionId()).orElse(null);
		if(election == null) {
			throw new RuntimeException("election not found");
		}
		
		
		Candidate candidate = candidateRepo.findById(dto.getCandidateId()).orElse(null);
		if(candidate == null) {
			throw new RuntimeException("Candidate not found");
		}
		
		User voter = userRepo.findById(dto.getVoterId()).orElse(null);
		if(voter == null) {
			throw new RuntimeException("Voter not found");
		}
		
		Vote vote = new Vote();
		vote.setElection(election);
		vote.setCandidate(candidate);
		vote.setVoter(voter);
		
		Vote saved = voteRepo.save(vote);
		
		VoteResponseDTO res = new VoteResponseDTO();
		res.setId(saved.getId());
		res.setElectionId(election.getId());
		res.setCandidateId(candidate.getId());
		res.setVoterId(voter.getId());
		res.setMessage("Vote cast successfully");
		return res;
	}
	
	public VoteResultDTO getResults(Long electionId) {
		Election election = electionRepo.findById(electionId).orElse(null);
		if(election == null) {
			throw new RuntimeException("Election not found");
		}
		
		List<Candidate> candidates = candidateRepo.findAll();
		
		List<CandidateResultDTO> resultList = new ArrayList<>();
		
		for(Candidate c : candidates) {
			
			if(c.getElection().getId().equals(electionId)) {
				CandidateResultDTO cr = new CandidateResultDTO();
				
				cr.setCandidateId(c.getId());
				cr.setCandidateName(c.getName());
				
				int totalVotes = voteRepo.countByCandidate_IdAndElection_Id(c.getId(), electionId);
				cr.setTotalVotes(totalVotes);
				
				resultList.add(cr);
			}
		}
		
		VoteResultDTO finalResult = new VoteResultDTO();
		finalResult.setElectionId(election.getId());
		finalResult.setElectionTitle(election.getTitle());
		finalResult.setResults(resultList);
		
		return finalResult;
	}
	
	public WinnerDTO getWinner(Long electionId) {
		Election election = electionRepo.findById(electionId).orElse(null);
		if(election==null) {
			throw new RuntimeException("Election Not found");
		}
		
		List<Candidate> candidate = candidateRepo.findAll();
		
		Candidate winnerCandidate = null;
		int maxVotes = -1;
		
		for(Candidate c : candidate) {
			if(c.getElection().getId().equals(electionId)) {
				int votes = voteRepo.countByCandidate_IdAndElection_Id(c.getId(), electionId);
				
				if(votes>maxVotes) {
					maxVotes = votes;
					winnerCandidate = c;
				}
			}
		}
		
		if(winnerCandidate == null) {
			throw new RuntimeException("No candidates found for this election");
		}
		
		WinnerDTO dto = new WinnerDTO();
		dto.setCandidateId(winnerCandidate.getId());
		dto.setCandidateName(winnerCandidate.getName());
		dto.setTotalVotes(maxVotes);
		dto.setElectionTitle(election.getTitle());
		
		return dto;
	}
}
