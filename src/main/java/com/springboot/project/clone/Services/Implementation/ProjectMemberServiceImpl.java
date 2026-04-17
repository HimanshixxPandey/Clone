package com.springboot.project.clone.Services.Implementation;

import com.springboot.project.clone.Dto.Member.MemberResponse;
import com.springboot.project.clone.Dto.Member.InviteMemberRequest;
import com.springboot.project.clone.Dto.Member.UpdateMemberRoleRequest;
import com.springboot.project.clone.Entity.Project;
import com.springboot.project.clone.Entity.ProjectMember;
import com.springboot.project.clone.Entity.ProjectMemberId;
import com.springboot.project.clone.Entity.User;
import com.springboot.project.clone.Mapper.ProjectMemberMapper;
import com.springboot.project.clone.Repository.ProjectMemberRepository;
import com.springboot.project.clone.Repository.ProjectRepository;
import com.springboot.project.clone.Repository.UserRepository;
import com.springboot.project.clone.Services.ProjectMemberService;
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
public class ProjectMemberServiceImpl implements ProjectMemberService {
    ProjectMemberRepository projectMemberRepository;
    ProjectRepository projectRepository;
    ProjectMemberMapper projectMemberMapper;
    UserRepository userRepository;

    @PreAuthorize("security.canViewMembers(#projectId)")
    @Override
    public List<MemberResponse> getProjectMember(Long projectId, Long userId) {
        Project project = getfindAllAccessiblyByUserId(projectId,userId);
        return  projectMemberRepository.findByIdProjectId(projectId).
                stream()
                .map(projectMemberMapper::toProjectMemberResponseFromMember)
                .toList();
    }


    @PreAuthorize("security.canManageMember(#projectId)")
    @Override
    public MemberResponse inviteMember(Long projectId, InviteMemberRequest inviteMemberRequest, Long userId) {
        Project project = getfindAllAccessiblyByUserId(projectId, userId);
        User invitee = userRepository.findByUsername(inviteMemberRequest.username())
                .orElseThrow(() -> new RuntimeException("User with email " + inviteMemberRequest.username() + " does not exist"));

        if(invitee.getId().equals(userId)){
            throw new RuntimeException("You can not invite to yourself");
        }

        ProjectMemberId projectMemberId = new ProjectMemberId(projectId,invitee.getId());
        if(projectMemberRepository.existsById(projectMemberId)) {
            throw new RuntimeException("can not invite once again");
        }

        ProjectMember projectMember = ProjectMember.builder()
                .id(projectMemberId)
                .project(project)
                .user(invitee)
                .invitedAt(Instant.now())
                .projectRole(inviteMemberRequest.projectRole())
                .build();
        projectMemberRepository.save(projectMember);

        return projectMemberMapper.toProjectMemberResponseFromMember(projectMember);
    }

    @PreAuthorize("security.canManageMember(#projectId)")
    @Override
    public MemberResponse updateMemberRole(Long projectId, Long memberId, UpdateMemberRoleRequest inviteMemberRequest, Long userId) {
        Project project = getfindAllAccessiblyByUserId(projectId, userId);
        ProjectMemberId projectMemberId = new ProjectMemberId(projectId, memberId);
        ProjectMember projectMember = projectMemberRepository.findById(projectMemberId)
                .orElseThrow(() -> new RuntimeException("ProjectMember not found: " + projectMemberId));

        projectMember.setProjectRole(inviteMemberRequest.projectRole());
        projectMemberRepository.save(projectMember);
        return projectMemberMapper.toProjectMemberResponseFromMember(projectMember);
    }

    @PreAuthorize("security.canManageMember(#projectId)")
    @Override
    public void removeProjectMember(Long projectId, Long memberId, Long userId) {
        Project project = getfindAllAccessiblyByUserId(projectId, userId);
        ProjectMemberId projectMemberId = new ProjectMemberId(projectId, memberId);
        if(!projectMemberRepository.existsById(projectMemberId)){
            throw new RuntimeException("project not found");
        }
        projectMemberRepository.deleteById(projectMemberId);

    }

    private Project getfindAllAccessiblyByUserId(Long id, Long userId) {
        return projectRepository.findAllAccessiblyByUserId(id, userId).orElseThrow();
    }
}
