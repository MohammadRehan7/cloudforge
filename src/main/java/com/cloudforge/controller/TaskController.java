package com.cloudforge.controller;

import com.cloudforge.dto.TaskRequest;
import com.cloudforge.entity.Task;
import com.cloudforge.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects/{projectId}/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    @PostMapping
    public Task createTask(
            @PathVariable String projectId,
            @RequestBody TaskRequest request
    ) {

        Task task =
                Task.builder()
                        .title(request.getTitle())
                        .description(
                                request.getDescription()
                        )
                        .status(
                                request.getStatus()
                        )
                        .build();

        return taskService.createTask(
                projectId,
                task
        );
    }

    @GetMapping
    public List<Task> getTasks(
            @PathVariable String projectId
    ) {

        return taskService.getTasksByProject(
                projectId
        );
    }

    @PutMapping("/{taskId}")
    public Task updateTask(
            @PathVariable String taskId,
            @RequestBody TaskRequest request
    ) {

        Task task =
                Task.builder()
                        .title(request.getTitle())
                        .description(
                                request.getDescription()
                        )
                        .status(
                                request.getStatus()
                        )
                        .build();

        return taskService.updateTask(
                taskId,
                task
        );
    }

    @DeleteMapping("/{taskId}")
    public void deleteTask(
            @PathVariable String taskId
    ) {
        taskService.deleteTask(taskId);
    }
}
