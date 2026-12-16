package com.notebook.nb;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Formula;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

@Getter
@Setter
@Entity
@Table(name = "nb_hts")
public class Hash {
    @Column(name = "id")
    @Id
    //@GeneratedValue(strategy = GenerationType.IDENTITY)
    //@Formula("select nextval('nb_seq') id;")
    private int id;

    @Column(name = "ht")
    private String hash;

    @Column(name = "alias")
    private String alias;

    @Column(name = "user_id")
    private int userId;

    public Hash(){

    }

    public Hash(String hash){
        this.hash=hash;
    }

    public Hash(int id, int userId, String hash, String alias){
        this.id=id;
        this.userId=userId;
        this.hash=hash;
        this.alias=alias;

    }
}
