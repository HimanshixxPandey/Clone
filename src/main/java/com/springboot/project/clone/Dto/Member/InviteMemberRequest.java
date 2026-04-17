package com.springboot.project.clone.Dto.Member;

import com.springboot.project.clone.Enums.ProjectRole;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record InviteMemberRequest (
        @Email @NotBlank String username, @NotNull  ProjectRole projectRole){
}
