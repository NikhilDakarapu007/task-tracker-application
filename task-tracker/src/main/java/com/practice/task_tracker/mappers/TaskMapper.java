package com.practice.task_tracker.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.practice.task_tracker.dto.TaskRequestDTO;
import com.practice.task_tracker.dto.TaskResponseDTO;
import com.practice.task_tracker.model.Task;

@Mapper(componentModel = "spring")
public interface TaskMapper {
    TaskResponseDTO toDTO(Task task);
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Task toEntity(TaskRequestDTO taskRequestDTO);
}
