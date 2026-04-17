package com.springboot.project.clone.Services.Implementation;

import com.springboot.project.clone.Dto.Subscriptiom.PlanResponse;
import com.springboot.project.clone.Services.PlanService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlanServiceImpl implements PlanService {
    @Override
    public List<PlanResponse> getAllActivePlans() {
        return List.of();
    }
}
