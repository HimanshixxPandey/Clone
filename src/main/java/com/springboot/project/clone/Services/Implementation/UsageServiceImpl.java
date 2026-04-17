package com.springboot.project.clone.Services.Implementation;

import com.springboot.project.clone.Dto.Subscriptiom.PlanLimitResponse;
import com.springboot.project.clone.Dto.Subscriptiom.UsageTodayResponse;
import com.springboot.project.clone.Services.UsageService;
import org.springframework.stereotype.Service;

@Service
public class UsageServiceImpl implements UsageService {
    @Override
    public UsageTodayResponse getTodayUsageOfUser(Long userId) {
        return null;
    }

    @Override
    public PlanLimitResponse getCurrentSubscriptionLimit(Long userId) {
        return null;
    }
}
