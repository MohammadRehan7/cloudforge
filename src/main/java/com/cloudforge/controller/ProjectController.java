package com.cloudforge.controller;

import com.cloudforge.dto.ProjectRequest;
import com.cloudforge.entity.Project;
import com.cloudforge.service.ProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
@RequiredArgsConstructor
public class ProjectController {

    private final ProjectService projectService;

    @PostMapping
    public Project createProject(
            @RequestBody ProjectRequest request
    ) {

        Project project =
                Project.builder()
                        .name(request.getName())
                        .description(
                                request.getDescription()
                        )
                        .build();

        return projectService.createProject(
                project
        );
    }

    @GetMapping
    public List<Project> getProjects() {
        return projectService.getAllProjects();
    }

    @GetMapping("/{id}")
    public Project getProject(
            @PathVariable String id
    ) {
        return projectService.getProjectById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteProject(
            @PathVariable String id
    ) {
        projectService.deleteProject(id);
    }
}
