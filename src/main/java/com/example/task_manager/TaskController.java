package com.example.task_manager;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/tasks")
public class TaskController {

    @Autowired
    private TaskService taskService;

    @GetMapping
    public String taskList(Model model) {
        model.addAttribute("tasks", taskService.getProductList());
        model.addAttribute("task", new Task());
        return "tasks";
    }

    @PostMapping
    public String saveTask(@ModelAttribute Task task) {
        taskService.saveTask(task);
        return "redirect:/tasks";
    }

    @PostMapping("/delete/{id}")
    public String deleteTask(@PathVariable Long id) {
        Task task = new Task();
        task.setId(id);
        taskService.deleteTask(task);
        return "redirect:/tasks";
    }

    // Внутрь класса TaskController
    @PostMapping("/complete/{id}")
    public String completeTask(@PathVariable Long id) {
        // Вызываем сервис
        taskService.completeTask(id);
        // Перезагружаем страницу
        return "redirect:/tasks";
    }


}
