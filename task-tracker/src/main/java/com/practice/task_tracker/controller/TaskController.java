package com.practice.task_tracker.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.practice.task_tracker.dto.TaskRequestDTO;
import com.practice.task_tracker.dto.TaskResponseDTO;
import com.practice.task_tracker.model.Task;
import com.practice.task_tracker.service.TaskService;

@RestController
@RequestMapping("api/tasks")
public class TaskController {
    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping("/Alltasks")
    public Page<Task> getAllTasks(Pageable pageable) {
        return taskService.getTasks(pageable);
    }

    @PostMapping("/task")
    public ResponseEntity<HttpStatus> createTask(@RequestBody TaskRequestDTO task){
        taskService.createNewTask(task);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @GetMapping("/task/{id}")
    public ResponseEntity<TaskResponseDTO> getTaskById(@PathVariable Long id){
        return new ResponseEntity<>(taskService.getTask(id), HttpStatus.OK);
    }

    @DeleteMapping("/deleteTask/{id}")
    public ResponseEntity<HttpStatus> deleteTaskById(@PathVariable Long id){
        taskService.deleteTask(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
