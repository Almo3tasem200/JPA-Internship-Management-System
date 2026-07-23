package com.example.jpainternshipmanagementsystem.entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

import java.time.LocalDateTime;

@Entity
@Table(name = "submission")
public class Submission {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "submissionid")
    private int submissionId;

    // Many submissions to one assignment (composite pk InternProject)
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumns({
            @JoinColumn(name = "internid", referencedColumnName = "internid"),
            @JoinColumn(name = "projectid", referencedColumnName = "projectid")
    })
    private InternProject internProject;

    @Column(name = "submitted_at", nullable = false)
    private LocalDateTime submitted_at;

    @Min(0)
    @Max(100)
    @Column(name = "score", nullable = false)
    private int score;

    public void setScore(int score) {
        this.score = score;
    }
}
