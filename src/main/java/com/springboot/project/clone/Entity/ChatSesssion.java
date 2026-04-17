package com.springboot.project.clone.Entity;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.Instant;


@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ChatSesssion {

    String title;
    Project project;
    User user;
    Instant createdAt;
    Instant updatedAt;
    Instant deletedAt;
}
