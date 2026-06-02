package com.Professor.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.Professor.Entity.ProfessorEntity;
import com.Professor.Repository.ProfessorRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProfessorService {

	private final ProfessorRepository professorRepository;
	
	public List<ProfessorEntity>listarTodosProf(){
		return professorRepository.findAll();
	}
	
	public Optional<ProfessorEntity>buscarPorId(Long id){
		return professorRepository.findById(id);
	}
	public ProfessorEntity salvarProf(ProfessorEntity professorEntity) {
		return professorRepository.save(professorEntity);
	}
	
	public void deletar(Long id) {
		professorRepository.deleteById(id);
	}
	
	
}
