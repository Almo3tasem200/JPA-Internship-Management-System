package com.example.jpainternshipmanagementsystem.entity;


import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "project",
        indexes = @Index(name = "idx_status", columnList = "status"))
public class Project {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "projectid")
    private int projectId;

    @Column(name = "projectname", nullable = false, unique = true)
    private String projectName;

    public int getProjectId() {
        return projectId;
    }

    public String getProjectName() {
        return projectName;
    }

    public ProjectStatus getStatus() {
        return status;
    }


    public enum ProjectStatus {
        planned,
        active,
        completed
    }

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private ProjectStatus status;

    @OneToMany(mappedBy = "project", cascade = CascadeType.ALL)
    private List<InternProject> internProjects = new ArrayList<>();

}
