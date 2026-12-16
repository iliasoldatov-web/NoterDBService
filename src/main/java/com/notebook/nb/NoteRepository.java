package com.notebook.nb;

import entities.Note;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface NoteRepository extends JpaRepository<Note, Integer> {
    Optional<Note> findById(Integer id);
    void deleteById(Integer id);

}
