package com.springboot.project.clone.Entity;


import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.Instant;

@Builder
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ProjectFiles {

    Long id;
    Project project;
    String path;
    String miniObjectKey;
    User createdBy;
    User updatedBy;
    Instant createdAt;
    Instant updatedAt;


}
