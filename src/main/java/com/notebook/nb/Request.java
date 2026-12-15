package com.notebook.nb;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Request {
    String tgUserId;
    String type;
    String hash;
    String fileName;
    String mimeType;
    String message;
    String fileBase64;
    String cnt;

    @Override
    public String toString(){
        return "type=<"+type +"> hash =<"+hash+">" +" message =<"+message+">";
    }
}
