package com.springboot.project.clone.Dto.Subscriptiom;

import java.time.Instant;

public record SubscriptionResponse (PlanResponse planResponse, String status, Instant periodEnd, Long TokenUsedThisCycle){
}
