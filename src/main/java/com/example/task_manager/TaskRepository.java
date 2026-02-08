package com.example.task_manager;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    // Удалите эту строку: List<Task> findByStatus(String status); ❌

    List<Task> findByTitle(String title);          // ✅ (было findByName)
    List<Task> findByCompleted(boolean completed); // ✅
}
