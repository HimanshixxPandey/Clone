package com.springboot.project.clone.Controller;

import com.springboot.project.clone.Dto.Project.FileContentResponse;
import com.springboot.project.clone.Dto.Project.FileNode;
import com.springboot.project.clone.Services.FileService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/projects/{projectId}/files")
public class FileController {
    private final FileService fileService;

    @GetMapping
    ResponseEntity<List<FileNode>> getFileTree(@PathVariable Long projectId){
        Long userId = 1L;
        return ResponseEntity.ok(fileService.getFile(projectId, userId));
    }

    @PostMapping("/{*path}")
    ResponseEntity<List<FileContentResponse>> getFile(@PathVariable Long projectId, @PathVariable String path){
        Long userId = 1L;
        return ResponseEntity.ok(fileService.getFileContent(path, projectId));
    }
}
