package com.example.notesapp.repository;

import com.example.notesapp.model.Note;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NoteRepository extends JpaRepository<Note, Long> {
    
    // Find notes by title containing the given text (case-insensitive)
    List<Note> findByTitleContainingIgnoreCaseOrderByCreatedAtDesc(String title);
    
    // Find notes by content containing the given text (case-insensitive)
    List<Note> findByContentContainingIgnoreCaseOrderByCreatedAtDesc(String content);
    
    // Find notes by title or content containing the given text (case-insensitive)
    @Query("SELECT n FROM Note n WHERE LOWER(n.title) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR LOWER(n.content) LIKE LOWER(CONCAT('%', :searchTerm, '%')) ORDER BY n.createdAt DESC")
    List<Note> findByTitleOrContentContainingIgnoreCase(@Param("searchTerm") String searchTerm);
    
    // Find all notes ordered by creation date (newest first)
    List<Note> findAllByOrderByCreatedAtDesc();
} 