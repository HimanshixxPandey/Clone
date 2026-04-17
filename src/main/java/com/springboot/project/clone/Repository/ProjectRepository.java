package com.springboot.project.clone.Repository;

import com.springboot.project.clone.Entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ProjectRepository extends JpaRepository<Project,Long> {
    @Query("""
        select p from Project p
        where p.deletedAt IS NULL
          AND EXISTS (
              SELECT 1 FROM ProjectMember PM
              WHERE PM.id.projectId = p.id
                AND PM.id.userId = :userId
          )
        ORDER BY p.updatedAt DESC
    """)
    List<Project> findAllAccessiblyByUser(@Param("userId") Long userId);

    @Query("""
            select p from Project p
            where p.id = :projectId
            AND p.deletedAt IS NULL
                        AND EXISTS (
              SELECT 1 FROM ProjectMember PM
              WHERE PM.id.projectId =:projectId
                AND PM.id.userId = :userId
          )
            """)
    Optional<Project> findAllAccessiblyByUserId(@Param("projectId") Long projectId, @Param("userId") Long userId);
}
