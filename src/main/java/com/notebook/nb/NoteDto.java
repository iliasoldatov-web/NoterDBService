package com.notebook.nb;

import entities.Note;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class NoteDto {
    private List<Note> notes;
    private List<Hash> hashs;

    NoteDto(List<Note >notes, List<Hash> hashs){
        this.notes=notes;
        this.hashs=hashs;
    }
    NoteDto(){

    }
}
