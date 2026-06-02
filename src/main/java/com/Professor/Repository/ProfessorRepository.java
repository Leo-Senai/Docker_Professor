package com.Professor.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Professor.Entity.ProfessorEntity;

public interface ProfessorRepository extends JpaRepository<ProfessorEntity, Long>{

}
