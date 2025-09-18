package com.abitmedia.task.controller;

import com.abitmedia.auth.service.impl.JwtService;
import com.abitmedia.model.response.Response;
import com.abitmedia.task.model.dto.request.CreateTaskRequest;
import com.abitmedia.task.model.dto.request.UpdateTaskRequest;
import com.abitmedia.task.model.dto.response.TaskResponse;
import com.abitmedia.task.service.impl.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TaskController {

    @Autowired
    private TaskService taskService;

    @PostMapping("")
    public ResponseEntity<?> createTask(@Valid @RequestBody CreateTaskRequest createTaskRequest){
        taskService.create(createTaskRequest);
        Response response = new Response(null,"Task created");
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @GetMapping("")
    public ResponseEntity<?> getAllTask(){
        List<TaskResponse> tasks = taskService.findAll();
        Response response = new Response(tasks,"Task fetching");
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @GetMapping("/user")
    public ResponseEntity<?> getAllTaskByUser(){
        List<TaskResponse> tasks = taskService.findByUser();
        Response response = new Response(tasks,"Task fetching");
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateTask(@PathVariable  Long id,@Valid @RequestBody UpdateTaskRequest updateTaskRequest){
        taskService.update(id,updateTaskRequest);
        Response response = new Response(null,"Task updated");
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTask(@PathVariable  Long id){
        taskService.deleteById(id);
        Response response = new Response(null,"Task deleted");
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

}
