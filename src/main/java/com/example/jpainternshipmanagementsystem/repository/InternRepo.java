package com.example.jpainternshipmanagementsystem.repository;


import com.example.jpainternshipmanagementsystem.dto.SpecialDetailsDTO;
import com.example.jpainternshipmanagementsystem.entity.Intern;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface InternRepo extends JpaRepository<Intern, Integer> {

    List<Intern> findInternByInternEmail(String internEmail);

    //• interns in Backend
    @Query("select i from Intern i join fetch i.mentor join fetch i.track where i.track.trackName = :trackName")
    List<Intern> findInternByTrackName(@Param("trackName") String trackNam);

    List<Intern> findByMentorIsNull();


    @Query("select i from Intern i join fetch i.mentor WHERE i.mentor.mentorName = :mentorName")
    List<Intern> findInternByMentorName(String mentorMentorName);

    List<Intern> findInternByStartDateAfter(LocalDate startDateAfter);

    @Query("select i from Intern i join fetch i.mentor WHERE i.mentor.mentorName = :mentorName")
    List<Intern> findInternsByMentorName(@Param("mentorName") String mentorName);

    @Query("select internName from Intern")
    List<Intern> findAllInterns();

    //• interns with track and mentor
    @Query("select i from Intern i join fetch i.track JOIN FETCH i.mentor")
    List<Intern> findInternsWithTrackAndMentor();

    //• count interns per track
    @Query("select t.trackName, count(i) from Intern i join i.track t group by t.trackName")
    List<Object[]> countInternPerTrack();

    //• count interns per mentor
    @Query("select m.mentorName, count(i) from Intern i join i.mentor m group by m.mentorName")
    List<Object[]> countInternPerMentor();

    //Optional Projection Exercise using DTO
    @Query("""
            select new com.example.jpainternshipmanagementsystem.dto.SpecialDetailsDTO(
                i.internName,
                i.internEmail,
                i.track.trackName,
                i.mentor.mentorName
            )
            from Intern i
            """)
    List<SpecialDetailsDTO> findSpecialDetails();

    // indexes
    List<Intern> findByTrack_TrackId(Integer trackId);

}

