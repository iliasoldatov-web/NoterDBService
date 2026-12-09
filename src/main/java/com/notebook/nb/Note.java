package com.notebook.nb;

import jakarta.persistence.Column;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Table(name = "nb_notes")
@Getter
@Setter
public class Note {

    Note(int id, int tgUserId, String msg, String hash, byte[] docBytes, String fileName, String mimeType) {
        this.id = id;
        this.tgUserId = tgUserId;
        this.msg = msg;
        this.hash = hash;
        this.docBytes = docBytes;
        this.fileName = fileName;
        this.mimeType = mimeType;
    }


    @Column(name = "id")
    private int id;
    private String fileName;
    private String mimeType;

    private byte[] docBytes;

    @Column(name = "tg_user_id")
    private int tgUserId;

    @Column(name = "msg")
    private String msg;
    @Column(name = "hash")
    private String hash;

    @Override
    public String toString() {
        return this.getHash() + " " + this.getMsg();
    }
}
