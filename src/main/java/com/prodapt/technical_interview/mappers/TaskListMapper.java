package com.prodapt.technical_interview.mappers;

import com.prodapt.technical_interview.domain.dto.TaskListDto;
import com.prodapt.technical_interview.domain.entities.TaskList;

public interface TaskListMapper {
    TaskList fromDto(TaskListDto taskListDto);
    TaskListDto toDto(TaskList taskList);
}
