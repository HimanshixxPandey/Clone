package com.springboot.project.clone.Dto.Subscriptiom;

public record UsageTodayResponse(
        Integer tokenUsed,
        Integer tokenLimit,
        Integer previewRunning,
        Integer previewLimit
        ) {
}
