package com.prodapt.technical_interview.mappers;

import com.prodapt.technical_interview.domain.dto.TaskDto;
import com.prodapt.technical_interview.domain.entities.Task;

public interface TaskMapper {
    Task fromDto(TaskDto taskDto);

    TaskDto toDto(Task task);
}
