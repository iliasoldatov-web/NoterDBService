package com.notebook.nb;

public class Command {
    public String getTgUserId() {
        return tgUserId;
    }

    public void setTgUserId(String tgUserId) {
        this.tgUserId = tgUserId;
    }

    String tgUserId;
    String type;
    String hash;
    String message;

    public void setType(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }

    public String getHash() {
        return hash;
    }

    public void setHash(String hash) {
        this.hash = hash;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
