package in.spring.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.spring.dto.ElectionRequestDTO;
import in.spring.dto.ElectionResponseDTO;
import in.spring.entity.Election;
import in.spring.repo.ElectionRepository;

@Service
public class ElectionService {
	
	@Autowired
	private ElectionRepository electionRepo;

	public ElectionResponseDTO createElection(ElectionRequestDTO dto) {
		Election election = new Election();
		election.setTitle(dto.getTitle());
		election.setDescription(dto.getDescription());
		election.setStatus("Open");
		
		Election saved = electionRepo.save(election);
		
		ElectionResponseDTO res = new ElectionResponseDTO();
		res.setId(saved.getId());
		res.setTitle(saved.getTitle());
		res.setDescription(saved.getDescription());
		res.setStatus(saved.getStatus());
		
		return res;
	}
	
	public List<ElectionResponseDTO> getAll(){
		
		List<Election> elections = electionRepo.findAll();
		List<ElectionResponseDTO> list = new ArrayList<>();
		
		for(Election e : elections) {
			ElectionResponseDTO dto = new ElectionResponseDTO();
			dto.setId(e.getId());
			dto.setTitle(e.getTitle());
			dto.setDescription(e.getDescription());
			dto.setStatus(e.getStatus());
			list.add(dto);
		}
		return list;
	}
}
