package in.spring.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.spring.entity.Vote;

@Repository
public interface VoteRepository extends JpaRepository<Vote, Long> {

	boolean existsByVoterIdAndElectionId(Long voterId, Long electionId);
	
	int countByCandidate_IdAndElection_Id(Long candidateId, Long electionId);
}
