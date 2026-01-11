package com.practice.task_tracker.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class TaskResponseDTO {
    private long id;
    private String title;
    private String description;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
