package com.springboot.project.clone.Mapper;

import com.springboot.project.clone.Dto.Project.ProjectResponse;
import com.springboot.project.clone.Dto.Project.ProjectSummaryResponse;
import com.springboot.project.clone.Entity.Project;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProjectMapper {
    ProjectResponse toProjectResponse(Project project);
    ProjectSummaryResponse toProjectSummaryResponse(Project project);
    List<ProjectSummaryResponse> toListProjectSummaryResponse(List<Project> projects);
}
