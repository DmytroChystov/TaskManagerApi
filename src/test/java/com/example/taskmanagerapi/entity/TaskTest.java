package com.example.taskmanagerapi.entity;


import com.example.taskmanagerapi.enums.TaskStatus;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class TaskTest {

    @Test
    @DisplayName("Должен корректно создавать объект Task и устанавливать поля")
    void shouldCreateTaskWithLombok() {
        User user = new User();
        user.setUsername("admin");

        Task task = new Task();
        task.setTitle("Тест");
        task.setDescription("Описание");
        task.setStatus(TaskStatus.IN_PROGRESS);
        task.setOwner(user);

        assertThat(task.getTitle()).isEqualTo("Тест");
        assertThat(task.getStatus()).isEqualTo(TaskStatus.IN_PROGRESS);
        assertThat(task.getOwner().getUsername()).isEqualTo("admin");

    }

    @Test
    @DisplayName("TODO")
    void  shouldCreateTaskWithTodo() {
        Task task = new Task();
        assertThat(task.getStatus()).isEqualTo(TaskStatus.TODO);
    }
}
