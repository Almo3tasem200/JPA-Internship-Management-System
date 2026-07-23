package com.example.jpainternshipmanagementsystem.repository;

import com.example.jpainternshipmanagementsystem.entity.Intern;
import com.example.jpainternshipmanagementsystem.entity.Track;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;


public interface TrackRepo extends JpaRepository<Track, Integer> {

    @Query("Select trackName FROM Track ")
    List<Intern> findAllTracks();

}
