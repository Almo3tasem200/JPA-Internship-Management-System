package com.example.jpainternshipmanagementsystem.entity;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "track")
public class Track {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "trackid")
    private int trackId;

    @Column(name = "trackname", nullable = false, unique = true)
    private String trackName;


    @OneToMany(mappedBy = "track", cascade = CascadeType.ALL)
    private List<Intern> trackInterns = new ArrayList<>();
}
