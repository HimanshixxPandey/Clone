package com.springboot.project.clone.Controller;

import com.springboot.project.clone.Dto.Member.MemberResponse;
import com.springboot.project.clone.Dto.Member.InviteMemberRequest;
import com.springboot.project.clone.Dto.Member.UpdateMemberRoleRequest;
import com.springboot.project.clone.Services.ProjectMemberService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/projects/{projectId}/members")
public class ProjectMemberController {
    private final ProjectMemberService projectMemberService;

    @GetMapping
    ResponseEntity<List<MemberResponse>>getProjectMembers(@PathVariable Long projectId) {
        Long userId = 1L;
        return  ResponseEntity.ok(projectMemberService.getProjectMember(projectId, userId));
    }

    @PostMapping
    ResponseEntity<MemberResponse>inviteMember(@PathVariable Long projectId, @RequestBody @Valid InviteMemberRequest inviteMemberRequest) {
        Long userId = 1L;
        return  ResponseEntity.status(HttpStatus.CREATED).body(projectMemberService.inviteMember(projectId, inviteMemberRequest, userId));
    }

    @PatchMapping("/{memberId}")
    ResponseEntity<MemberResponse>updateMemberRole(
            @PathVariable Long projectId,
            @PathVariable Long memberId,
            @RequestBody @Valid UpdateMemberRoleRequest updateMemberRoleRequest) {
        Long userId = 1L;
        return  ResponseEntity.ok(projectMemberService.updateMemberRole(projectId,memberId, updateMemberRoleRequest, userId));
    }

    @DeleteMapping("/{memberId}")
    ResponseEntity<Void>removeMember(
            @PathVariable Long projectId,
            @PathVariable Long memberId,
            @RequestBody InviteMemberRequest inviteMemberRequest) {
        Long userId = 1L;
        projectMemberService.removeProjectMember(projectId, memberId, userId);
        
        return ResponseEntity.noContent().build();
    }
}
