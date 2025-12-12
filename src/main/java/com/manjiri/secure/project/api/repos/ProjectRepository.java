package com.manjiri.secure.project.api.repos;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.manjiri.secure.project.api.entities.Project;
import com.manjiri.secure.project.api.entities.User;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {
	
	List<Project> findByOwner(User owner);

}
