package com.springboot.project.clone.Services;

import com.springboot.project.clone.Dto.Project.ProjectRequest;
import com.springboot.project.clone.Dto.Project.ProjectResponse;
import com.springboot.project.clone.Dto.Project.ProjectSummaryResponse;

import java.util.List;

public interface ProjectService {
    List<ProjectSummaryResponse> getUserProjects();

    ProjectResponse getUserProjectById(Long userId);

    ProjectResponse createProject(ProjectRequest projectRequest);

    ProjectResponse updateProject(Long id, ProjectRequest projectRequest);

    void softDelete(Long id);
}
