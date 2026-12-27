package com.nexusswarm.service;

import com.nexusswarm.dto.TaskRequest;
import com.nexusswarm.entity.Task;
import com.nexusswarm.entity.TaskPriority;
import com.nexusswarm.entity.TaskStatus;
import com.nexusswarm.repository.TaskRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class TaskService {

    private final TaskRepository taskRepository;
    private final ActivityService activityService;

    public TaskService(TaskRepository taskRepository, ActivityService activityService) {
        this.taskRepository = taskRepository;
        this.activityService = activityService;
    }

    public List<Task> getAllTasks() {
        return taskRepository.findAllByOrderByCreatedAtDesc();
    }

    public Optional<Task> getTaskById(Long id) {
        return taskRepository.findById(id);
    }

    public Task createTask(TaskRequest request) {
        Task task = new Task(
                request.getTitle().trim(),
                request.getZone().trim().toUpperCase(),
                TaskPriority.fromString(request.getPriority()),
                TaskStatus.fromString(request.getStatus()),
                request.getAssignedTo() != null ? request.getAssignedTo().trim() : "Unassigned"
        );
        Task saved = taskRepository.save(task);
        activityService.log("<b>" + saved.getAssignedTo() + "</b> assigned new task in Zone " + saved.getZone() + ": " + saved.getTitle(), "var(--cyan)");
        return saved;
    }

    public Task advanceTaskStatus(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Task not found with ID: " + id));

        boolean advanced = task.advanceStatus();
        if (advanced) {
            Task saved = taskRepository.save(task);
            String label = saved.getStatus() == TaskStatus.DOING ? "In progress" : "Done";
            String color = saved.getStatus() == TaskStatus.DONE ? "var(--green)" : "var(--orange)";
            activityService.log("Task \"<b>" + saved.getTitle() + "</b>\" moved to <b>" + label + "</b>", color);
            return saved;
        }
        return task;
    }

    public void deleteTask(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Task not found with ID: " + id));
        taskRepository.delete(task);
        activityService.log("Task removed: <b>" + task.getTitle() + "</b>", "var(--red)");
    }

    public long getTotalTasks() {
        return taskRepository.count();
    }

    public long getCompletedTasks() {
        return taskRepository.countByStatus(TaskStatus.DONE);
    }
}
