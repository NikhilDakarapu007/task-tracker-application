package com.practice.task_tracker.service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.practice.task_tracker.dto.TaskRequestDTO;
import com.practice.task_tracker.dto.TaskResponseDTO;
import com.practice.task_tracker.exceptionHandler.TaskNotFoundException;
import com.practice.task_tracker.mappers.TaskMapper;
import com.practice.task_tracker.model.Task;
import com.practice.task_tracker.repository.TaskRepo;

@Service
public class TaskService {
    private final TaskMapper taskMapper;
    private final TaskRepo taskRepo;
    public TaskService(TaskRepo taskRepo, TaskMapper taskMapper) {
        this.taskRepo = taskRepo;
        this.taskMapper = taskMapper;
    }
    @SuppressWarnings("null")
    public Page<Task> getTasks(Pageable pageable) {
        return taskRepo.findAll(pageable);
    }
    @SuppressWarnings("null")
    public HttpStatus createNewTask(TaskRequestDTO taskRequestDTO){
        if (taskRequestDTO == null) {
            throw new IllegalArgumentException("Task cannot be null");
        }else{
            Task task= taskMapper.toEntity(taskRequestDTO);
            taskRepo.save(task);
        }
        return HttpStatus.CREATED;
    }
    public TaskResponseDTO getTask(Long id){
        if(id == null){
            throw new IllegalArgumentException("ID cannot be null");
        }   
        Task task= taskRepo.findById(id).orElseThrow(()-> new TaskNotFoundException("Task not found"));
        return taskMapper.toDTO(task);
    }
    public void deleteTask(long id){
        taskRepo.deleteById(id);
    }
}
