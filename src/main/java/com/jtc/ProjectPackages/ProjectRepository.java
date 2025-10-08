package com.jtc.ProjectPackages;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {


    Project findByProjectId(String projectId);


    Optional<Project> findByName(String name);


}