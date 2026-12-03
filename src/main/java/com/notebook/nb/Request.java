package com.notebook.nb;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Request {
    public String getTgUserId() {
        return tgUserId;
    }

    public void setTgUserId(String tgUserId) {
        this.tgUserId = tgUserId;
    }

    String tgUserId;
    String type;
    String hash;

    String fileName;
    String mimeType;

    public void setFileBase64(String fileBase64) {
        this.fileBase64 = fileBase64;
    }

    String message;

    public String getFileBase64() {
        return fileBase64;
    }

    String fileBase64;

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
