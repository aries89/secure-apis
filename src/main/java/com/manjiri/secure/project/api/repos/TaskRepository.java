package com.manjiri.secure.project.api.repos;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.manjiri.secure.project.api.entities.Task;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long>{
	
	Page<Task> findByProjectId(Long projectId,Pageable pageable);
	
	Page<Task> findByAssignedToId(Long id,Pageable pageable);

}
