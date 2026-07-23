package com.example.jpainternshipmanagementsystem;

import com.example.jpainternshipmanagementsystem.entity.InternProject;
import com.example.jpainternshipmanagementsystem.entity.Project;
import com.example.jpainternshipmanagementsystem.entity.Submission;
import com.example.jpainternshipmanagementsystem.repository.InternProjectRepo;
import com.example.jpainternshipmanagementsystem.repository.ProjectRepo;
import com.example.jpainternshipmanagementsystem.repository.SubmissionRepo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.util.List;

@SpringBootTest
public class TestMethods {
    @Autowired
    private SubmissionRepo submissionRepo;

    @Autowired
    private ProjectRepo projectRepo;

    @Autowired
    private InternProjectRepo internProjectRepo;

    @Test
    void scoreValidation() {
        Submission submission = new Submission();
        submission.setScore(85);
    }

    @Test
    void testFindByStatus() {
        Long projects =
                projectRepo.countByStatus(Project.ProjectStatus.planned);

        System.out.println(projects + " project/s " + Project.ProjectStatus.planned);
    }

    //findProjectByStatus
    @Test
    void testFindProjectByStatus() {
        List<Project> projects =
                projectRepo.findProjectByStatus(Project.ProjectStatus.planned);
        for (Project project : projects) {
            System.out.println(
                    project.getProjectId() + " - " +
                            project.getProjectName() + " - " +
                            project.getStatus()
            );
        }
    }

    //findInternProjectByAssignedAt
    @Test
    void testFindInternProjectByAssignedAt() {
        List<InternProject> internProjects = internProjectRepo.findInternProjectByAssignedAt(LocalDate.of(2026, 7, 23));
        for (InternProject ip : internProjects) {
            System.out.println(
                    "Project name: " + ip.getProject().getProjectName() + "\n - " +
                            "Intern name: " + ip.getIntern().getInternName() + "\n - " +
                            "Assigned At: " + ip.getAssignedAt()
            );
        }
    }
}
