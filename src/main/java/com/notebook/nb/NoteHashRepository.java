package com.notebook.nb;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface NoteHashRepository extends JpaRepository<NoteHash, Integer> {
    Optional<NoteHash> findById(Integer id);
    void deleteById(Integer id);

}
