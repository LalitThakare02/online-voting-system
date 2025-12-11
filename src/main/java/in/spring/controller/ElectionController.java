package in.spring.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.spring.dto.ElectionRequestDTO;
import in.spring.dto.ElectionResponseDTO;
import in.spring.service.ElectionService;

@RestController
@RequestMapping("/elections")
public class ElectionController {

	@Autowired
	private ElectionService electionService;
	
	@PostMapping
	public ElectionResponseDTO create(@RequestBody ElectionRequestDTO dto) {
		return electionService.createElection(dto);
	}
	
	@GetMapping
	public List<ElectionResponseDTO> getAll(){
		return electionService.getAll();
	}
}
