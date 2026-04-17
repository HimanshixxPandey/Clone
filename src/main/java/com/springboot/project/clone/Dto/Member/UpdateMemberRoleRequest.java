package com.springboot.project.clone.Dto.Member;

import com.springboot.project.clone.Enums.ProjectRole;
import jakarta.validation.constraints.NotNull;

public record UpdateMemberRoleRequest(
        @NotNull ProjectRole projectRole) {
}
