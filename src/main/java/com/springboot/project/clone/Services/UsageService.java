package com.springboot.project.clone.Services;

import com.springboot.project.clone.Dto.Subscriptiom.PlanLimitResponse;
import com.springboot.project.clone.Dto.Subscriptiom.UsageTodayResponse;

public interface UsageService {
    UsageTodayResponse getTodayUsageOfUser(Long userId);

    PlanLimitResponse getCurrentSubscriptionLimit(Long userId);
}
