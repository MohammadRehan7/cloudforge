package com.cloudforge.service;

import com.cloudforge.entity.Project;
import com.cloudforge.entity.Task;
import com.cloudforge.repository.ProjectRepository;
import com.cloudforge.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;

    private final ProjectRepository projectRepository;

    public Task createTask(
            String projectId,
            Task task
    ) {

        Project project =
                projectRepository
                        .findById(projectId)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Project not found"
                                )
                        );

        task.setProject(project);

        return taskRepository.save(task);
    }

    public List<Task> getTasksByProject(
            String projectId
    ) {
        return taskRepository
                .findByProjectId(projectId);
    }

    public Task updateTask(
            String taskId,
            Task updatedTask
    ) {

        Task task =
                taskRepository
                        .findById(taskId)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Task not found"
                                )
                        );

        task.setTitle(
                updatedTask.getTitle()
        );

        task.setDescription(
                updatedTask.getDescription()
        );

        task.setStatus(
                updatedTask.getStatus()
        );

        return taskRepository.save(task);
    }

    public void deleteTask(
            String taskId
    ) {
        taskRepository.deleteById(taskId);
    }
}
