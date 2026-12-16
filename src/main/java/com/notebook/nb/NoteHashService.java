package com.notebook.nb;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class NoteHashService {
    private final NoteHashRepository noteHashRepository;

    public NoteHashService(NoteHashRepository noteHashRepository) {
        this.noteHashRepository = noteHashRepository;
    }

    @Transactional
    public NoteHash createNoteHash(int id, int noteId, int hashId) {
        return noteHashRepository.save(new NoteHash(id, noteId, hashId));
    }

    @Transactional(readOnly = true)
    public Optional<NoteHash> getNoteHashById(Integer id) {
        return noteHashRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public List<NoteHash> getAllNoteHashs() {
        return noteHashRepository.findAll();
    }

    @Transactional
    public void deleteNoteHash(Integer id) {
        noteHashRepository.deleteById(id);
    }
}

