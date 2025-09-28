package com.prodapt.technical_interview.domain.dto;

import java.time.LocalDateTime;
import java.util.UUID;

import com.prodapt.technical_interview.domain.entities.TaskPriority;
import com.prodapt.technical_interview.domain.entities.TaskStatus;

public record TaskDto(
        UUID id,
        String title,
        String description,
        LocalDateTime dueDate,
        TaskPriority priority,
        TaskStatus status) {

}
