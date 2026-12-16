package com.notebook.nb;


import entities.Note;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
public class NoteService {

    private final NoteRepository noteRepository;

    public NoteService(NoteRepository noteRepository) {
        this.noteRepository = noteRepository;
    }

    @Transactional
    public Note createNote(int id, int tgUserId, String msg, String hash, byte[] docBytes, String fileName, String mimeType) {
        return noteRepository.save(new Note(id, tgUserId, msg, hash, docBytes, fileName, mimeType));
    }

    @Transactional(readOnly = true)
    public Optional<Note> getNoteById(Integer id) {
        return noteRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public List<Note> getAllNotes() {
        return noteRepository.findAll();
    }

    @Transactional
    public void deleteNote(Integer id) {
        noteRepository.deleteById(id);
    }
}