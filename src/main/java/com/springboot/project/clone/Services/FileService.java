package com.springboot.project.clone.Services;

import com.springboot.project.clone.Dto.Project.FileContentResponse;
import com.springboot.project.clone.Dto.Project.FileNode;

import java.util.List;

public interface FileService {
    List<FileContentResponse> getFileContent(String projectId, Long path);

    List<FileNode> getFile(Long projectId, Long userId);
}
