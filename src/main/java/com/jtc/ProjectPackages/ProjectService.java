package com.jtc.ProjectPackages;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectService {

    @Autowired
    private ProjectRepository projectRepo;

    public Project addProject(Project project) {
        project.setProjectId(generateProjectId());
        return projectRepo.save(project);
    }

    public Project getProjectById(String projectId) {
        return projectRepo.findByProjectId(projectId);

    }


    private String generateProjectId() {
        long count = projectRepo.count() + 1;
        return String.format("project-%03d", count);
    }
}

