package com.springboot.project.clone.Mapper;

import com.springboot.project.clone.Dto.Auth.SignUpRequest;
import com.springboot.project.clone.Dto.Auth.UserProfilerResponse;
import com.springboot.project.clone.Entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    User toEntity(SignUpRequest request);

    UserProfilerResponse toUserProfilerResponse(User user);
}
