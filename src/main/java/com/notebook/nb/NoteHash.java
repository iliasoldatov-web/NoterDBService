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
    //@GeneratedValue(strategy = GenerationType.IDENTITY)
    //@Formula("select nextval('nb_seq') id;")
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
}
