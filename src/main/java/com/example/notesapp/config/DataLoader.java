package com.example.notesapp.config;

import com.example.notesapp.model.Note;
import com.example.notesapp.repository.NoteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {
    
    private final NoteRepository noteRepository;
    
    @Autowired
    public DataLoader(NoteRepository noteRepository) {
        this.noteRepository = noteRepository;
    }
    
    @Override
    public void run(String... args) throws Exception {
        // Only load data if the repository is empty
        if (noteRepository.count() == 0) {
            loadSampleNotes();
        }
    }
    
    private void loadSampleNotes() {
        Note note1 = new Note("Welcome to Notes App", "This is your first note! You can create, edit, delete, and search through your notes.");
        Note note2 = new Note("Shopping List", "Milk, Bread, Eggs, Cheese, Tomatoes");
        Note note3 = new Note("Meeting Notes", "Discuss project timeline, assign tasks, review budget");
        Note note4 = new Note("Ideas", "Build a mobile app, learn a new language, start a blog");
        Note note5 = new Note("Reminders", "Call dentist tomorrow, pay electricity bill, buy birthday gift");
        
        noteRepository.save(note1);
        noteRepository.save(note2);
        noteRepository.save(note3);
        noteRepository.save(note4);
        noteRepository.save(note5);
        
        System.out.println("Sample notes loaded successfully!");
    }
} 