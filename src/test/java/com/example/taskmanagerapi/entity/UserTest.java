package com.example.taskmanagerapi.entity;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class UserTest {

    @Test
    @DisplayName("Проверка пользователя")
    void shouldCreateUserWithDefaults() {
        User user = new User();
        user.setUsername("cheetah_user");
        user.setPassword("password");

        assertThat(user.getUsername()).isEqualTo("cheetah_user");
        assertThat(user.getRole()).isEqualTo("ROLE_USER");
        assertThat(user.getEnabled()).isTrue();
        assertThat(user.getTasks()).isEmpty();
    }

    @Test
    @DisplayName("Добавляем список пользователя")
    void shouldAddTaskToUser() {
        User user = new User();
        Task task = new Task();
        task.setTitle("title");
        task.setOwner(user);

        user.getTasks().add(task);

        assertThat(user.getTasks()).hasSize(1);
        assertThat(user.getTasks().get(0).getTitle()).isEqualTo("title");
    }
}
