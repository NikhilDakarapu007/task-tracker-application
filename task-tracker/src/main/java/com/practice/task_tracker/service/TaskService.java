package com.practice.task_tracker.service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.practice.task_tracker.exceptionHandler.TaskNotFoundException;
import com.practice.task_tracker.model.Task;
import com.practice.task_tracker.repository.TaskRepo;

@Service
public class TaskService {
    private final TaskRepo taskRepo;
    public TaskService(TaskRepo taskRepo){
        this.taskRepo = taskRepo;
    }
    public Page<Task> getTasks(Pageable pageable) {
        return taskRepo.findAll(pageable);
    }
    public HttpStatus createNewTask(Task task){
        if (task == null) {
            throw new IllegalArgumentException("Task cannot be null");
        }
        taskRepo.save(task);
        return HttpStatus.CREATED;
    }
    public Task getTask(Long id){
        if(id == null){
            throw new IllegalArgumentException("ID cannot be null");
        }   
        return taskRepo.findById(id).orElseThrow(()-> new TaskNotFoundException("Task not found"));
    }
    public void deleteTask(long id){
        taskRepo.deleteById(id);
    }
}
