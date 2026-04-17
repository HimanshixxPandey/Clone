package com.springboot.project.clone.Services;

import com.springboot.project.clone.Dto.Subscriptiom.SubscriptionResponse;

import java.util.List;

public interface SubscriptionService {
    List<SubscriptionResponse> getCurrentSubscription(Long userId);
}
