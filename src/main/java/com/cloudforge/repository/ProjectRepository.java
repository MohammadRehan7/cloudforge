package com.cloudforge.repository;

import com.cloudforge.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepository
        extends JpaRepository<Project, String> {
}
