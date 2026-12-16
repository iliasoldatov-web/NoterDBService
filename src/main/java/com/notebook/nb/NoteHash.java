package com.notebook.nb;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Formula;

@Getter
@Setter
@Entity
@Table(name = "nb_notes_hts")
public class NoteHash {
    @Column(name = "id")
    @Id
    @SequenceGenerator(name = "nb_seq", sequenceName = "nb_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "nb_seq")
    private int id;

    @Column(name = "note_id")
    private int noteId;

    @Column(name = "ht_id")
    private int htId;

    public NoteHash(){

    }
    public NoteHash(int id, int noteId, int htId){
        this.id=id;
        this.noteId=noteId;
        this.htId=htId;
    }
    public NoteHash(int noteId, int htId){
        this.noteId=noteId;
        this.htId=htId;
    }
}
