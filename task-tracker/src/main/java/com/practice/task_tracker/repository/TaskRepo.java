package com.practice.task_tracker.repository;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Repository;

import com.practice.task_tracker.model.Task;


@Repository
public interface TaskRepo extends JpaRepository<Task, Long> {
    @Override
    @NonNull
    Page<Task> findAll(@NonNull Pageable pageable);

    public List<Task> findByStatus(String status);
    public void deleteTaskById(Long id);
}