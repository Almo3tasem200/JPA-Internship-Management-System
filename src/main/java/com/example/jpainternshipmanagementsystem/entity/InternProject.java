package com.example.jpainternshipmanagementsystem.entity;


import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

// Explicit entity to choose because it has an additional column "assigned_at"

@Entity
@Table(name = "intern_project", indexes = @Index(name = "idx_internProject_project_id", columnList = "projectId"))
public class InternProject {
    @EmbeddedId
    private InternProjectKey id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @MapsId("internId") //Embedded primary key
    @JoinColumn(name = "internid")
    private Intern intern;


    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @MapsId("projectId") //Embedded primary key
    @JoinColumn(name = "projectid")
    private Project project;

    @Column(name = "assigned_at", nullable = false)
    private LocalDate assignedAt;

    @OneToMany(mappedBy = "internProject", cascade = CascadeType.ALL)
    private List<Submission> submissions = new ArrayList<>();

    public Project getProject() {
        return project;
    }

    public Intern getIntern() {
        return intern;
    }

    public LocalDate getAssignedAt() {
        return assignedAt;
    }
}
