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
    @SequenceGenerator(name = "nb_seq", sequenceName = "nb_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "nb_seq")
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

    public Hash(int userId, String hash, String alias){
        this.userId=userId;
        this.hash=hash;
        this.alias=alias;

    }

    public Hash(int id, int userId, String hash, String alias){
        this.id=id;
        this.userId=userId;
        this.hash=hash;
        this.alias=alias;

    }
}
