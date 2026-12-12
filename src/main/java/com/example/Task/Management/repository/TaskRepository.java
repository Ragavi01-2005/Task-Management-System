package com.example.Task.Management.repository;

import com.example.Task.Management.entity.Task;
import com.example.Task.Management.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByUser(User user);

    long countByUser(User user);

    long countByUserAndCompleted(User user, boolean completed);
}