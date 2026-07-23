package com.example.jpainternshipmanagementsystem.repository;

import com.example.jpainternshipmanagementsystem.entity.Intern;
import com.example.jpainternshipmanagementsystem.entity.InternProject;
import com.example.jpainternshipmanagementsystem.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface InternProjectRepo extends JpaRepository<InternProject, Integer>{


    // all projects assigned to a given intern
    List<InternProject> findByInternInternId(int internId);

    // all interns assigned to a given project
    List<InternProject> findByProjectProjectId(int projectId);

    //assignments created on or after a given date
    List<InternProject> findByAssignedAtIsAfter(LocalDate assignedAtAfter);

    // projects assigned to Omar Nabil
    @Query("select ip.project.projectName from InternProject ip where ip.intern.internName = :internName")
    List<Project> findProjectByInternName(@Param("internName") String internName);



    @Query("select ip from InternProject ip join fetch ip.intern join fetch ip.project where ip.assignedAt >= :assigned_at")
    List<InternProject> findInternProjectByAssignedAt(@Param("assigned_at")LocalDate assigned_at);

    //• interns and their projects
    @Query("select ip.intern.internName, ip.project.projectName from InternProject ip")
    List<Object[]> findAllInternProjects();




}

// An interface inherited from JpaRepository: provides all the basic methods you need for handling data.
//
//  With JpaRepository, you don’t need to write SQL queries for common operations like:
//
//    Saving data
//    Updating data
//    Deleting data
//    Fetching data

//  saveAll()
//  getById()
//  flush(): Flushes all pending changes to the database.
//  saveAndFlush(): Saves an entity and flushes changes instantly
//    save the entity-Immediately send SQL to the database.
//  deleteAllInBatch(): Deletes multiple entities in a single batch query.
