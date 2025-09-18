package com.abitmedia.task.service;


import com.abitmedia.task.model.dto.request.CreateTaskRequest;
import com.abitmedia.task.model.dto.request.UpdateTaskRequest;
import com.abitmedia.task.model.dto.response.TaskResponse;
import com.abitmedia.user.model.entity.User;

import java.util.List;

public interface ITaskService {
    void create(CreateTaskRequest createTaskRequest);
    void update(Long id, UpdateTaskRequest updateTaskRequest);
    List<TaskResponse> findAll();
    List<TaskResponse> findByUser();
    void deleteById(Long id);
}
