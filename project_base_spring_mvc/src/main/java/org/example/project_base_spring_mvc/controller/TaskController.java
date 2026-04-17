package org.example.project_base_spring_mvc.controller;

import org.example.project_base_spring_mvc.model.TaskItem;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
public class TaskController {
    private final List<TaskItem> taskList;

    public TaskController() {
        this.taskList = new ArrayList<>(List.of(
                new TaskItem("1", "Task 1", null, "High"),
                new TaskItem("2", "Task 2", null, "Medium"),
                new TaskItem("3", "Task 3", null, "Low")
        ));
    }

    @GetMapping("/")
    public String redirectToTasks(Model model) {
        return "redirect:/tasks";
    }

    @GetMapping("/tasks")
    public String showTaskList(Model model) {
        model.addAttribute("taskList", taskList);
        return "task-list";
    }

    @GetMapping("/tasks/form")
    public String showAddTaskForm(Model model) {
        model.addAttribute("task", new TaskItem());
        return "task-form";
    }

    @PostMapping("/tasks/form/add")
    public String addTask(@ModelAttribute TaskItem task) {
        taskList.add(task);
        return "redirect:/tasks";
    }
}
