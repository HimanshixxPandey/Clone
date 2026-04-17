package com.springboot.project.clone.Mapper;

import com.springboot.project.clone.Dto.Member.MemberResponse;
import com.springboot.project.clone.Entity.ProjectMember;
import com.springboot.project.clone.Entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProjectMemberMapper {
    @Mapping(target = "id", source = "id")
    @Mapping(target = "projectRole", constant = "OWNER")
    MemberResponse toProjectMemberResponseFromOwner (User user);
    @Mapping(target = "id", source = "id.userId")
    @Mapping(target = "email", source = "user.username")
    @Mapping(target = "name", source = "user.name")
    @Mapping(target = "invitedAt", source = "invitedAt")
    MemberResponse toProjectMemberResponseFromMember(ProjectMember projectMember);
}
