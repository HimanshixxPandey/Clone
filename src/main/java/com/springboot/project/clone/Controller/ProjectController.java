package com.springboot.project.clone.Controller;

import com.springboot.project.clone.Dto.Project.ProjectRequest;
import com.springboot.project.clone.Dto.Project.ProjectResponse;
import com.springboot.project.clone.Dto.Project.ProjectSummaryResponse;
import com.springboot.project.clone.Services.ProjectService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/projects")
public class ProjectController {
    private final ProjectService projectService;

    @GetMapping
    ResponseEntity<List<ProjectSummaryResponse>> getMyProjects(){
        return ResponseEntity.ok(projectService.getUserProjects());
    }

    @GetMapping("/{id}")
    ResponseEntity<ProjectResponse> getProjectById(@PathVariable Long id){
        return ResponseEntity.ok(projectService.getUserProjectById(id));

    }

    @PostMapping()
    ResponseEntity<ProjectResponse> createProject(@RequestBody @Valid  ProjectRequest projectRequest){
        return ResponseEntity.status(HttpStatus.CREATED).body(projectService.createProject(projectRequest));
    }

    @PatchMapping("/{id}")
    ResponseEntity<ProjectResponse> updateProject(@PathVariable Long id, @RequestBody @Valid ProjectRequest projectRequest){
        return  ResponseEntity.ok(projectService.updateProject(id, projectRequest));
    }


    @DeleteMapping("/{id}")
    ResponseEntity<Void> DeleteProject(@PathVariable Long id){
        projectService.softDelete(id);
        return ResponseEntity.noContent().build();

    }


}
