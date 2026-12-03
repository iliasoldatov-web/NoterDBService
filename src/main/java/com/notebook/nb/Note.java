package com.notebook.nb;

import jakarta.persistence.Column;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Table(name="nb_notes")
@Getter
@Setter
public class Note {

    public int getId() {
        return id;
    }
    Note(){

    }
    Note(int id, int tgUserId, String msg, String hash, byte[] docBytes, String fileName, String mimeType){
        this.id=id;
        this.tgUserId = tgUserId;
        this.msg=msg;
        this.hash=hash;
        this.docBytes=docBytes;
        this.fileName=fileName;
        this.mimeType=mimeType;
    }
    public void setId(int id) {
        this.id = id;
    }
    @Column(name="id")
    private int id;
    private String fileName;
    private String mimeType;

    public byte[] getDocBytes() {
        return docBytes;
    }

    public void setDocBytes(byte[] docBytes) {
        this.docBytes = docBytes;
    }

    private byte[]  docBytes;

    public int getTgUserId() {
        return tgUserId;
    }

    public void setTgUserId(int tgUserId) {
        this.tgUserId = tgUserId;
    }
    @Column(name="tg_user_id")
    private int tgUserId;

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }
    @Column(name="msg")
    private String msg;
    @Column(name="hash")
    private String hash;

    public String getHash() {
        return hash;
    }

    public void setHash(String hash) {
        this.hash = hash;
    }

    @Override
    public String toString(){
        return this.getHash() + " " + this.getMsg();
    }
}
