package com.springboot.project.clone.Services.Implementation;

import com.springboot.project.clone.Dto.Project.FileContentResponse;
import com.springboot.project.clone.Dto.Project.FileNode;
import com.springboot.project.clone.Services.FileService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FileServiceImpl implements FileService {
    @Override
    public List<FileContentResponse> getFileContent(String projectId, Long path) {
        return List.of();
    }

    @Override
    public List<FileNode> getFile(Long projectId, Long userId) {
        return List.of();
    }
}
