package com.springboot.project.clone.Security;

import com.springboot.project.clone.Enums.ProjectPermission;
import com.springboot.project.clone.Repository.ProjectMemberRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Component;

@Component("security")
@RequiredArgsConstructor
@FieldDefaults(makeFinal = true, level = AccessLevel.PRIVATE)
public class SecurityExpression {

    AuthUtil authUtil;
    ProjectMemberRepository projectMemberRepository;
    public boolean hasPermissions(Long projectId, ProjectPermission projectPermission){
        Long userId = authUtil.getCurrentUserId();
        return projectMemberRepository.findRoleByUserIdAndProjectId(projectId, userId).map((role)->
                        role.getPermissions().contains(projectPermission)
        ).orElse(false);

    }


    public boolean canEditProject(Long projectId){
        return hasPermissions(projectId,ProjectPermission.VIEW);

    }

    public boolean canViewProject(Long projectId){
        return hasPermissions(projectId,ProjectPermission.EDIT);
    }

    public boolean canDeleteProject(Long projectId){
        return hasPermissions(projectId,ProjectPermission.DELETE);

    }
    public boolean canViewMembers(Long projectId){
        return hasPermissions(projectId,ProjectPermission.VIEW_MEMBERS);
    }

    public boolean canManageMember(Long projectId){
        return hasPermissions(projectId,ProjectPermission.MANAGE_MEMBERS);

    }
}
