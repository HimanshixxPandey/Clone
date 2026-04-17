package com.springboot.project.clone.Dto.Member;

import com.springboot.project.clone.Enums.ProjectRole;

import java.time.Instant;

public record MemberResponse(Long id, String email, String name, String avatarUrl, ProjectRole projectRole, Instant invitedAt) {
}
