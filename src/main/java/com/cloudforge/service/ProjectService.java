package com.cloudforge.service;

import com.cloudforge.entity.Project;
import com.cloudforge.entity.User;
import com.cloudforge.repository.ProjectRepository;
import com.cloudforge.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProjectService {

    private final ProjectRepository projectRepository;

    private final UserRepository userRepository;

    public Project createProject(
            Project project,
            String email
    ) {

        User user = userRepository
                .findByEmail(email)
                .orElseThrow(
                        () -> new RuntimeException(
                                "User not found"
                        )
                );

        project.setOwner(user);

        return projectRepository.save(project);
    }

    public List<Project> getProjectsByUser(
            String email
    ) {
        return projectRepository
                .findByOwnerEmail(email);
    }

    public Project getProjectById(
            String id
    ) {
        return projectRepository
                .findById(id)
                .orElseThrow(
                        () -> new RuntimeException(
                                "Project not found"
                        )
                );
    }

    public Project updateProject(
            String id,
            Project updatedProject
    ) {

        Project project =
                projectRepository
                        .findById(id)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Project not found"
                                )
                        );

        project.setName(
                updatedProject.getName()
        );

        project.setDescription(
                updatedProject.getDescription()
        );

        return projectRepository.save(
                project
        );
    }

    public void deleteProject(
            String id
    ) {
        projectRepository.deleteById(id);
    }
}
