package com.cloudforge.service;

import com.cloudforge.entity.Project;
import com.cloudforge.repository.ProjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProjectService {

    private final ProjectRepository projectRepository;

    public Project createProject(
            Project project
    ) {
        return projectRepository.save(project);
    }

    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    public Project getProjectById(
            String id
    ) {
        return projectRepository.findById(id)
                .orElseThrow(
                        () -> new RuntimeException(
                                "Project not found"
                        )
                );
    }

    public void deleteProject(
            String id
    ) {
        projectRepository.deleteById(id);
    }
}
