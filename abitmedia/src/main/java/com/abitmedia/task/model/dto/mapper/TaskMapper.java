package com.abitmedia.task.model.dto.mapper;


import com.abitmedia.task.model.dto.request.CreateTaskRequest;
import com.abitmedia.task.model.dto.request.UpdateTaskRequest;
import com.abitmedia.task.model.dto.response.TaskResponse;
import com.abitmedia.task.model.entity.Task;
import com.abitmedia.user.model.entity.User;

import java.util.List;
import java.util.stream.Collectors;

public class TaskMapper {

    public static Task toCreateEntity(CreateTaskRequest createTaskRequest, User user){
        return Task
                .builder()
                .title(createTaskRequest.title())
                .description(createTaskRequest.description())
                .user(user)
                .build();
    }

    public static void toUpdateEntity(UpdateTaskRequest updateTaskRequest, Task task){
        task.setDescription(updateTaskRequest.description());
        task.setTitle(task.getTitle());
        task.setStatus(updateTaskRequest.status());
    }

    public static List<TaskResponse> toListTaskResponse(List<Task> tasks){
        return tasks.stream().map(TaskMapper::toTaskResponse).collect(Collectors.toList());
    }

    public static TaskResponse toTaskResponse(Task task){
        return TaskResponse
                .builder()
                .id(task.getId())
                .createdAt(task.getCreatedAt())
                .description(task.getDescription())
                .status(task.getStatus())
                .updatedAt(task.getUpdatedAt())
                .title(task.getTitle())
                .build();
    }


}
