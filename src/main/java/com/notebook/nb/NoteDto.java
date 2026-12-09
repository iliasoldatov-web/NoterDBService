package com.notebook.nb;

import java.util.List;

public class NoteDto {
    public List<Note> getNotes() {
        return notes;
    }

    public void setNotes(List<Note> notes) {
        this.notes = notes;
    }

    List<Note> notes;

    NoteDto(List<Note> notes) {
        this.notes = notes;
    }


}
