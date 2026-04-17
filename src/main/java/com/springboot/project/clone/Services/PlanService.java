package com.springboot.project.clone.Services;

import com.springboot.project.clone.Dto.Subscriptiom.PlanResponse;

import java.util.List;

public interface PlanService {

    List<PlanResponse> getAllActivePlans();
}
