package com.example.Task.Management.controller;

import com.example.Task.Management.entity.Task;
import com.example.Task.Management.entity.User;
import com.example.Task.Management.service.TaskService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping("/")
    public String home(Model model, HttpSession session) {

        User user = (User) session.getAttribute("user");

        if (user == null) {
            return "redirect:/login";
        }

        model.addAttribute("user", user);
        model.addAttribute("tasks", taskService.getAllTasks(user));
        model.addAttribute("task", new Task());

        model.addAttribute("totalTasks",
                taskService.getTotalTasks(user));

        model.addAttribute("completedTasks",
                taskService.getCompletedTasks(user));

        model.addAttribute("pendingTasks",
                taskService.getPendingTasks(user));

        return "index";
    }

    @PostMapping("/add")
    public String addTask(
            @ModelAttribute Task task,
            HttpSession session) {

        User user = (User) session.getAttribute("user");

        if (user == null) {
            return "redirect:/login";
        }

        task.setUser(user);
        task.setCompleted(false);

        taskService.saveTask(task);

        return "redirect:/";
    }

    @GetMapping("/complete/{id}")
    public String completeTask(
            @PathVariable Long id,
            HttpSession session) {

        User user = (User) session.getAttribute("user");

        if (user == null) {
            return "redirect:/login";
        }

        Task task = taskService.getTaskById(id).orElse(null);

        if (task != null &&
                task.getUser() != null &&
                task.getUser().getId().equals(user.getId())) {

            task.setCompleted(true);
            taskService.saveTask(task);
        }

        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String editTask(
            @PathVariable Long id,
            Model model,
            HttpSession session) {

        User user = (User) session.getAttribute("user");

        if (user == null) {
            return "redirect:/login";
        }

        Task task = taskService.getTaskById(id).orElse(null);

        if (task == null ||
                task.getUser() == null ||
                !task.getUser().getId().equals(user.getId())) {

            return "redirect:/";
        }

        model.addAttribute("task", task);

        return "edit";
    }

    @PostMapping("/update/{id}")
    public String updateTask(
            @PathVariable Long id,
            @RequestParam String title,
            @RequestParam String description,
            @RequestParam(defaultValue = "false") boolean completed,
            HttpSession session) {

        User user = (User) session.getAttribute("user");

        if (user == null) {
            return "redirect:/login";
        }

        Task existingTask =
                taskService.getTaskById(id).orElse(null);

        if (existingTask == null) {
            return "redirect:/";
        }

        if (existingTask.getUser() == null ||
                !existingTask.getUser().getId().equals(user.getId())) {

            return "redirect:/";
        }

        existingTask.setTitle(title);
        existingTask.setDescription(description);
        existingTask.setCompleted(completed);

        taskService.saveTask(existingTask);

        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String deleteTask(
            @PathVariable Long id,
            HttpSession session) {

        User user = (User) session.getAttribute("user");

        if (user == null) {
            return "redirect:/login";
        }

        Task task = taskService.getTaskById(id).orElse(null);

        if (task != null &&
                task.getUser() != null &&
                task.getUser().getId().equals(user.getId())) {

            taskService.deleteTask(id);
        }

        return "redirect:/";
    }
}