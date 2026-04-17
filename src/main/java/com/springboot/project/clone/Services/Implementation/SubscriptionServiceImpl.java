package com.springboot.project.clone.Services.Implementation;

import com.springboot.project.clone.Dto.Subscriptiom.SubscriptionResponse;
import com.springboot.project.clone.Services.SubscriptionService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubscriptionServiceImpl implements SubscriptionService {
    @Override
    public List<SubscriptionResponse> getCurrentSubscription(Long userId) {
        return List.of();
    }

}
