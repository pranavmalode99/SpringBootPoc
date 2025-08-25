package com.example.notesapp.service;

import com.example.notesapp.dto.NoteRequest;
import com.example.notesapp.dto.NoteResponse;
import com.example.notesapp.model.Note;
import com.example.notesapp.repository.NoteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class NoteService {
    
    private final NoteRepository noteRepository;
    
    @Autowired
    public NoteService(NoteRepository noteRepository) {
        this.noteRepository = noteRepository;
    }
    
    // Create a new note
    public NoteResponse createNote(NoteRequest noteRequest) {
        Note note = new Note(noteRequest.getTitle(), noteRequest.getContent());
        Note savedNote = noteRepository.save(note);
        return convertToResponse(savedNote);
    }
    
    // Get all notes
    public List<NoteResponse> getAllNotes() {
        List<Note> notes = noteRepository.findAllByOrderByCreatedAtDesc();
        return notes.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    // Get note by ID
    public NoteResponse getNoteById(Long id) {
        Note note = noteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Note not found with id: " + id));
        return convertToResponse(note);
    }
    
    // Update note
    public NoteResponse updateNote(Long id, NoteRequest noteRequest) {
        Note note = noteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Note not found with id: " + id));
        
        note.setTitle(noteRequest.getTitle());
        note.setContent(noteRequest.getContent());
        
        Note updatedNote = noteRepository.save(note);
        return convertToResponse(updatedNote);
    }
    
    // Delete note
    public void deleteNote(Long id) {
        if (!noteRepository.existsById(id)) {
            throw new RuntimeException("Note not found with id: " + id);
        }
        noteRepository.deleteById(id);
    }
    
    // Search notes by title or content
    public List<NoteResponse> searchNotes(String searchTerm) {
        List<Note> notes = noteRepository.findByTitleOrContentContainingIgnoreCase(searchTerm);
        return notes.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    // Convert Note entity to NoteResponse DTO
    private NoteResponse convertToResponse(Note note) {
        return new NoteResponse(
                note.getId(),
                note.getTitle(),
                note.getContent(),
                note.getCreatedAt(),
                note.getUpdatedAt()
        );
    }
} 