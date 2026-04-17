package com.springboot.project.clone.Services;

import com.springboot.project.clone.Dto.Member.MemberResponse;
import com.springboot.project.clone.Dto.Member.InviteMemberRequest;
import com.springboot.project.clone.Dto.Member.UpdateMemberRoleRequest;

import java.util.List;

public interface ProjectMemberService {
    List<MemberResponse> getProjectMember(Long projectId, Long userId);

    MemberResponse inviteMember(Long projectId, InviteMemberRequest inviteMemberRequest, Long userId);

    MemberResponse updateMemberRole(Long projectId, Long memberId, UpdateMemberRoleRequest inviteMemberRequest, Long userId);

    void removeProjectMember(Long projectId, Long memberId, Long userId);
}
