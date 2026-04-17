package com.springboot.project.clone.Dto.Project;

import com.springboot.project.clone.Dto.Auth.UserProfilerResponse;

import java.time.Instant;

public record ProjectResponse(Long id, String name, Instant createdAt, Instant updatedAt, UserProfilerResponse owner) {
}
