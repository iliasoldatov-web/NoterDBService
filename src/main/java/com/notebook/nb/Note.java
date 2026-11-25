package com.notebook.nb;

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

    int id;

    public int getTgUserId() {
        return tgUserId;
    }

    public void setTgUserId(int tgUserId) {
        this.tgUserId = tgUserId;
    }

    int tgUserId;

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    String msg;
    String hash;

    public String getHash() {
        return hash;
    }

    public void setHash(String hash) {
        this.hash = hash;
    }


}
