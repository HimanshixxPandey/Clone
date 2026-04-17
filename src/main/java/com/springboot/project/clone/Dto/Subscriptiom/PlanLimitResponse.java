package com.springboot.project.clone.Dto.Subscriptiom;

public record PlanLimitResponse(
        String planName,
        Integer maxTokenPerDay,
        Integer maxProjects,
        boolean unlimitedAi) {
}
