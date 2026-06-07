package com.cloudforge.repository;

import com.cloudforge.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProjectRepository
        extends JpaRepository<Project, String> {

    List<Project> findByOwnerEmail(
            String email
    );
}
