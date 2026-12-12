package com.example.Task.Management.service;

import com.example.Task.Management.entity.Task;
import com.example.Task.Management.entity.User;
import com.example.Task.Management.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List<Task> getAllTasks(User user) {
        return taskRepository.findByUser(user);
    }

    public Task saveTask(Task task) {
        return taskRepository.save(task);
    }

    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }

    public Optional<Task> getTaskById(Long id) {
        return taskRepository.findById(id);
    }

    public long getTotalTasks(User user) {
        return taskRepository.countByUser(user);
    }

    public long getCompletedTasks(User user) {
        return taskRepository.countByUserAndCompleted(user, true);
    }

    public long getPendingTasks(User user) {
        return taskRepository.countByUserAndCompleted(user, false);
    }
}