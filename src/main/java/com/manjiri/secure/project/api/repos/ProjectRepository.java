package com.manjiri.secure.project.api.repos;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.manjiri.secure.project.api.entities.Project;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {
	
	Page<Project> findByOwnerId(Long ownerId,Pageable pageable);

}
