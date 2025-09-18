package com.abitmedia.task.model.dao;

import com.abitmedia.task.model.entity.Task;
import com.abitmedia.user.model.entity.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@ActiveProfiles("test")
class TaskDaoTest {
    @Autowired
    TaskDao taskDao;
    @Autowired
    TestEntityManager testEntityManager;
    private Long user1Id;

    @BeforeEach
    void setUp() {
        User user1 = User.builder()
                .name("Vladimir")
                .email("vladimirtest@gmail.com")
                .password("123456")
                .build();
        User user2 = User.builder()
                .name("Marcelo")
                .email("marcelotest@gmail.com")
                .password("123456")
                .build();
        testEntityManager.persist(user1);
        testEntityManager.persist(user2);

        Task task1 = Task.builder()
                .title("Task 1")
                .status("PENDING")
                .description("Desc 1")
                .user(user1)
                .build();
        Task task2 = Task.builder()
                .title("Task 2")
                .status("DONE")
                .description("Desc 2")
                .user(user2)
                .build();

        Task task3 = Task.builder()
                .title("Task 3")
                .status("PENDING")
                .description("Desc 3")
                .user(user1)
                .build();

        testEntityManager.persist(task1);
        testEntityManager.persist(task2);
        testEntityManager.persist(task3);
        testEntityManager.flush();

        user1Id = user1.getId();
    }

    @Test
    @DisplayName("findByUserId: returns only tasks that belong to the given user")
    void findByUserIdReturnsOnlyOwnedTasks() {
        List<Task> tasks = taskDao.findByUserId(user1Id);
        assertEquals(2, tasks.size());
        assertTrue(tasks.stream().allMatch(t -> t.getUser().getId().equals(user1Id)));
    }

    @Test
    @DisplayName("findByUserId: returns empty list when user has no tasks")
    void findByUserId_returnsEmptyForUserWithNoTasks() {
        User user3 = User.builder()
                .name("No Tasks")
                .email("no.tasks@example.com")
                .password("123")
                .build();
        testEntityManager.persistAndFlush(user3);
        List<Task> tasks = taskDao.findByUserId(user3.getId());
        assertTrue(tasks.isEmpty());
    }

}