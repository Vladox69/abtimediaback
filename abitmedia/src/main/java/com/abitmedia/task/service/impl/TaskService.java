package com.abitmedia.task.service.impl;

import com.abitmedia.auth.service.impl.JwtService;
import com.abitmedia.exception.UnauthorizedException;
import com.abitmedia.task.exception.TaskNotFound;
import com.abitmedia.task.model.dao.TaskDao;
import com.abitmedia.task.model.dto.mapper.TaskMapper;
import com.abitmedia.task.model.dto.request.CreateTaskRequest;
import com.abitmedia.task.model.dto.request.UpdateTaskRequest;
import com.abitmedia.task.model.dto.response.TaskResponse;
import com.abitmedia.task.model.entity.Task;
import com.abitmedia.task.service.ITaskService;
import com.abitmedia.user.exception.UserNotFound;
import com.abitmedia.user.model.dao.UserDao;
import com.abitmedia.user.model.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TaskService implements ITaskService {
    @Autowired
    private TaskDao taskDao;
    @Autowired
    private UserDao userDao;

    @Override
    @Transactional
    public void create(CreateTaskRequest createTaskRequest) {
        String userLogged = JwtService.getCurrentUserLogin();
        if(userLogged==null){
            throw new UnauthorizedException("Not authenticated");
        }else{
            User user =  userDao.findByEmail(userLogged);
            if(user==null){
                throw  new UsernameNotFoundException("User not found");
            }
            Task task = TaskMapper.toCreateEntity(createTaskRequest,user);
            taskDao.save(task);
        }
    }

    @Override
    @Transactional
    public void update(Long id, UpdateTaskRequest updateTaskRequest) {
        String userLogged = JwtService.getCurrentUserLogin();
        if(userLogged==null){
            throw new UnauthorizedException("Not authenticated");
        }else{
            User user =  userDao.findByEmail(userLogged);
            if(user==null){
                throw  new UsernameNotFoundException("User not found");
            }
            if(!user.getEmail().equals(userLogged)){
                throw new UnauthorizedException("You cant update this task");
            }else {
                Task task = taskDao.findById(id).orElse(null);
                if(task==null){
                    throw  new TaskNotFound("Task not found");
                }
                TaskMapper.toUpdateEntity(updateTaskRequest,task);
                taskDao.save(task);
            }
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<TaskResponse> findAll() {
        String userLogged = JwtService.getCurrentUserLogin();
        if(userLogged==null){
            throw new UnauthorizedException("Not authenticated");
        }else{
            List<Task> tasks = taskDao.findAll();
            return TaskMapper.toListTaskResponse(tasks);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<TaskResponse> findByUser() {
        String userLogged = JwtService.getCurrentUserLogin();
        if(userLogged==null){
            throw new UnauthorizedException("Not authenticated");
        }else{
            User user =  userDao.findByEmail(userLogged);
            if(user==null){
                throw  new UsernameNotFoundException("User not found");
            }
            List<Task> tasks = taskDao.findByUserId(user.getId());
            return TaskMapper.toListTaskResponse(tasks);
        }
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        String userLogged = JwtService.getCurrentUserLogin();
        if(userLogged==null){
            throw new UnauthorizedException("Not authenticated");
        }else{
            User user =  userDao.findByEmail(userLogged);
            if(user==null){
                throw  new UsernameNotFoundException("User not found");
            }
            Task task = taskDao.findById(id).orElse(null);
            if(task==null){
                throw  new TaskNotFound("Task not found");
            }
            if(!task.getUser().getEmail().equals(user.getEmail())){
                throw new UnauthorizedException("You cant delete this task");
            }else {
                taskDao.deleteById(id);
            }
        }
    }

}
