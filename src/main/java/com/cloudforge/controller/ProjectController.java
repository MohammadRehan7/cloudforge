package com.cloudforge.controller;

import com.cloudforge.dto.ProjectRequest;
import com.cloudforge.entity.Project;
import com.cloudforge.service.ProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
@RequiredArgsConstructor
public class ProjectController {

    private final ProjectService projectService;

    @PostMapping
    public Project createProject(
            @RequestBody ProjectRequest request,
            Authentication authentication
    ) {

        String email =
                authentication.getName();

        Project project =
                Project.builder()
                        .name(request.getName())
                        .description(
                                request.getDescription()
                        )
                        .build();

        return projectService.createProject(
                project,
                email
        );
    }

    @GetMapping
    public List<Project> getProjects(
            Authentication authentication
    ) {

        return projectService
                .getProjectsByUser(
                        authentication.getName()
                );
    }

    @GetMapping("/{id}")
    public Project getProject(
            @PathVariable String id
    ) {
        return projectService.getProjectById(id);
    }

    @PutMapping("/{id}")
    public Project updateProject(
            @PathVariable String id,
            @RequestBody ProjectRequest request
    ) {

        Project project =
                Project.builder()
                        .name(request.getName())
                        .description(
                                request.getDescription()
                        )
                        .build();

        return projectService.updateProject(
                id,
                project
        );
    }

    @DeleteMapping("/{id}")
    public void deleteProject(
            @PathVariable String id
    ) {
        projectService.deleteProject(id);
    }
}
