package com.notebook.nb;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Formula;

@Entity
@Table(name = "nb_tg_users")
@Getter
@Setter
public class User {
    @Column(name = "id")
    @Id
    @SequenceGenerator(name = "nb_seq", sequenceName = "nb_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "nb_seq")
    int id;

    @Column(name = "tg_id")
    String tgId;

    @Column(name = "tg_name")
    String tgName;

    public User(){

    }
    public User(int id, String tgId, String tgName){
        this.id=id;
        this.tgId= tgId;
        this.tgName=tgName;
    }

    public User(String tgId, String tgName){
        this.tgId= tgId;
        this.tgName=tgName;
    }
    @Override
    public String toString(){
        return "id=" +id +" tgId = "+tgId +" tgName="+tgName;
    }
}
