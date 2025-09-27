package com.lib.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lib.model.Task;

public interface TaskRepository extends JpaRepository<Task, Long>{

}
