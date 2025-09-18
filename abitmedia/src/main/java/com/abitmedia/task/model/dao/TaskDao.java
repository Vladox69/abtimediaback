package com.abitmedia.task.model.dao;

import com.abitmedia.task.model.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskDao extends JpaRepository<Task,Long> {
    List<Task> findByUserId(Long id);
}
