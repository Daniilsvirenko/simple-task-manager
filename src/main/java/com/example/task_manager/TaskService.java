package com.example.task_manager;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {
    @Autowired
    private TaskRepository repository;

    public TaskService() {}

    public List<Task> getProductList() {
        return repository.findAll();
    }

    public void saveTask(Task task) {
        repository.save(task);
    }

    public void deleteTask(Task task) {
        repository.delete(task);
    }

    public void completeTask(Long id) {
        // 1. Ищем задачу в базе
        Task task = repository.findById(id).orElse(null);

        // 2. Если нашли — меняем статус и сохраняем
        if (task != null) {
            task.setCompleted(true);
            repository.save(task); // Обновляем запись в базе
        }
    }



}
