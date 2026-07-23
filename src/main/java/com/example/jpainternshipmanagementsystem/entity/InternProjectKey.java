package com.example.jpainternshipmanagementsystem.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.io.Serializable;

@Embeddable
public class InternProjectKey implements Serializable {

    @Column(name = "internid", nullable = false)
    private int internId;
    @Column(name = "projectid", nullable = false)
    private int projectId;

}
