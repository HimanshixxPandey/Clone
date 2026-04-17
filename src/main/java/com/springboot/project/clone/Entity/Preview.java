package com.springboot.project.clone.Entity;


import com.springboot.project.clone.Enums.PreviewStatus;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.Instant;

@Builder
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Preview {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    String nameSpace;
    String podName;
    Project project;
    String previewUrl;
    Instant startedAt;
    Instant terminatedAt;
    Instant createdAt;
    PreviewStatus previewStatus;

}
