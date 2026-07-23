package com.example.jpainternshipmanagementsystem.entity;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "mentor")
public class Mentor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "mentorid")
    private int mentorId;

    @Column(name = "mentorname", nullable = false)
    private String mentorName;

    @Column(name = "mentoremail", nullable = false, unique = true)
    private String mentorEmail;

    @OneToMany(mappedBy = "mentor", cascade = CascadeType.ALL)
    private List<Intern> mentorInterns = new ArrayList<>();
}
