package com.example.jpainternshipmanagementsystem.entity;


import jakarta.persistence.*;
import org.springframework.data.domain.Sort;
import org.springframework.data.jdbc.repository.query.Query;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


@Entity
@Table(name = "intern",
        indexes =
                {
                        @Index(name = "idx_intern_track_id", columnList = "trackId"),
                        @Index(name = "idx_intern_mentor_id", columnList = "mentorId")
                }
)
public class Intern {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "internid")
    private int internId;

    @Column(name = "internname", nullable = false)
    private String internName;

    @Column(name = "internemail", nullable = false, unique = true)
    private String internEmail;

    //Do not load the mentor immediately, load Mentor only accessing it(join fetch).
    @ManyToOne(optional = true, fetch = FetchType.LAZY)
    @JoinColumn(name = "mentorid")
    private Mentor mentor;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "trackid")
    private Track track;

    @Column(name = "startdate", nullable = false)
    private LocalDate startDate;

    @OneToMany(mappedBy = "intern", cascade = CascadeType.ALL)
    private List<InternProject> projectInterns = new ArrayList<>();

    public void setMentor(Mentor mentor) {
        this.mentor = mentor;
    }
}
