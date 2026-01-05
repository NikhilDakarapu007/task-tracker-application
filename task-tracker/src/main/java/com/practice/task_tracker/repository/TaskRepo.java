package com.practice.task_tracker.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.practice.task_tracker.model.Task;

@Repository
public interface TaskRepo extends JpaRepository<Task, Long> {
}