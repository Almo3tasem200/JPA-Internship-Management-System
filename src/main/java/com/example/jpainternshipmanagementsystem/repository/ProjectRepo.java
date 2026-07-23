package com.example.jpainternshipmanagementsystem.repository;

import com.example.jpainternshipmanagementsystem.entity.Intern;
import com.example.jpainternshipmanagementsystem.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ProjectRepo extends JpaRepository<Project, Integer> {

    List<Project> findProjectByStatus(Project.ProjectStatus status);

    List<Project> findProjectByProjectName(String projectName);

    Long countByStatus(Project.ProjectStatus status);

    @Query("Select projectName FROM Project ")
    List<Intern> findAllProjects();

}
