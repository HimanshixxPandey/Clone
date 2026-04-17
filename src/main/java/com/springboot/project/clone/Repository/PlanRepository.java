package com.springboot.project.clone.Repository;

import com.springboot.project.clone.Entity.Plan;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlanRepository extends JpaRepository<Plan,Long> {
}
