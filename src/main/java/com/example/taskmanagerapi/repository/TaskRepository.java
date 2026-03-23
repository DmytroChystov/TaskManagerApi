package com.example.taskmanagerapi.repository;

import com.example.taskmanagerapi.entity.Task;
import com.example.taskmanagerapi.entity.User;
import com.example.taskmanagerapi.enums.TaskPriority;
import com.example.taskmanagerapi.enums.TaskStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByOwner(User owner);

    Page<Task> findByOwner(User owner, Pageable pageable);

    List<Task> findByOwnerAndStatus(User owner, TaskStatus status);

    List<Task> findByTitleContainingIgnoreCaseAndOwner(String title, User owner);

    List<Task> findByPriority(TaskPriority priority);
    List<Task> findByPriorityAndOwner(TaskPriority priority, User owner);

}
