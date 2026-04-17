package com.springboot.project.clone.Services;

import com.springboot.project.clone.Dto.Auth.UserProfilerResponse;

public interface UserService {
    UserProfilerResponse getProfile(Long userId);
}
