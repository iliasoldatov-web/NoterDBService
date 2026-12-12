package com.notebook.nb;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Hash {
    private String hash;
    Hash(String hash){
        this.hash=hash;
    }
}
