package com.springboot.project.clone.Services.Implementation;

import com.springboot.project.clone.Dto.Project.ProjectRequest;
import com.springboot.project.clone.Dto.Project.ProjectResponse;
import com.springboot.project.clone.Dto.Project.ProjectSummaryResponse;
import com.springboot.project.clone.Entity.Project;
import com.springboot.project.clone.Entity.ProjectMember;
import com.springboot.project.clone.Entity.ProjectMemberId;
import com.springboot.project.clone.Entity.User;
import com.springboot.project.clone.Enums.ProjectRole;
import com.springboot.project.clone.Error.ResourceNotFoundException;
import com.springboot.project.clone.Mapper.ProjectMapper;
import com.springboot.project.clone.Repository.ProjectMemberRepository;
import com.springboot.project.clone.Repository.ProjectRepository;
import com.springboot.project.clone.Repository.UserRepository;
import com.springboot.project.clone.Security.AuthUtil;
import com.springboot.project.clone.Services.ProjectService;
import jakarta.transaction.Transactional;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;


import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Transactional
public class ProjectServiceImpl implements ProjectService {
    ProjectRepository projectRepository;
    UserRepository userRepository;
    ProjectMapper projectMapper;
    ProjectMemberRepository projectMemberRepository;
    AuthUtil authUtil;
    @Override
    public List<ProjectSummaryResponse> getUserProjects() {

//        return  projectRepository.findAllAccessiblyByUser(id)
//                .stream()
//                .map(projectMapper::toProjectSummaryResponse)
//                .collect(Collectors.toList());
        Long userId = authUtil.getCurrentUserId();
        var projects = projectRepository.findAllAccessiblyByUser(userId);
        return projectMapper.toListProjectSummaryResponse(projects);
    }

    @Override
    @PreAuthorize("security.canViewProject(#projectId)")
    public ProjectResponse getUserProjectById(Long id) {
        Long userId = authUtil.getCurrentUserId();
        var project = getfindAllAccessiblyByUserId(id,userId);
        return projectMapper.toProjectResponse(project);
    }

    @Override
    public ProjectResponse createProject(ProjectRequest projectRequest) {
        Long userId = authUtil.getCurrentUserId();
//        User owner = userRepository.findById(userId).orElseThrow(()-> new ResourceNotFoundException("User",String.valueOf(userId)));
        User owner = userRepository.getReferenceById(userId);
        try {
            Project project = Project.builder()
                    .name(projectRequest.name())
                    .isPublic(false)
                    .build();
            projectRepository.save(project);
            ProjectMemberId projectMemberId = new ProjectMemberId(project.getId(), userId);
            ProjectMember projectMember = ProjectMember.builder().
                    projectRole(ProjectRole.OWNER)
                    .user(owner)
                    .invitedAt(Instant.now())
                    .project(project)
                    .id(projectMemberId)
                    .build();
            projectMemberRepository.save(projectMember);
            return  projectMapper.toProjectResponse(project);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @PreAuthorize("security.canEditProject(#projectId)")
    @Override
    public ProjectResponse updateProject(Long projectId, ProjectRequest projectRequest) {
        Long userId = authUtil.getCurrentUserId();
        Project project = getfindAllAccessiblyByUserId(projectId, userId);
        project.setName(projectRequest.name());
        project = projectRepository.save(project);
        return projectMapper.toProjectResponse(project);
    }

    @PreAuthorize("security.canDeleteProject(#projectId)")
    @Override
    public void softDelete(Long projectId) {
        Long userId = authUtil.getCurrentUserId();
        Project project = getfindAllAccessiblyByUserId(projectId, userId);
        project.setDeletedAt(Instant.now());
        projectRepository.save(project);

    }


    private Project getfindAllAccessiblyByUserId(Long id, Long userId) {
        return projectRepository.findAllAccessiblyByUserId(id, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Project", String.valueOf(id)));
    }

}
