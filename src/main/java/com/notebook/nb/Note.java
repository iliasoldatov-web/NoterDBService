package com.notebook.nb;

import jakarta.persistence.Column;
import jakarta.persistence.Table;

@Table(name="nb_notes")
public class Note {

    public int getId() {
        return id;
    }
    Note(){

    }
    Note(int id, int tgUserId, String msg, String hash){
        this.id=id;
        this.tgUserId = tgUserId;
        this.msg=msg;
        this.hash=hash;
    }
    public void setId(int id) {
        this.id = id;
    }
    @Column(name="id")
    int id;

    public int getTgUserId() {
        return tgUserId;
    }

    public void setTgUserId(int tgUserId) {
        this.tgUserId = tgUserId;
    }
    @Column(name="tg_user_id")
    int tgUserId;

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }
    @Column(name="msg")
    String msg;
    @Column(name="hash")
    String hash;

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
