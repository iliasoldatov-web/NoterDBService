package entities;

import jakarta.persistence.*;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

@Entity
@Table(name = "nb_notes")
@Getter
@Setter
@SQLDelete(sql = "UPDATE nb_notes SET active = false WHERE id = ?")
@SQLRestriction("active = true")
public class Note {
    public Note(){

    }
    public Note(int id, int tgUserId, String msg, String hash, byte[] docBytes, String fileName, String mimeType) {
        this.id = id;
        this.tgUserId = tgUserId;
        this.msg = msg;
        this.hash = hash;
        this.docBytes = docBytes;
        this.fileName = fileName;
        this.mimeType = mimeType;
    }

    @Column(name = "id")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "file_name")
    private String fileName;

    @Column(name = "mime_type")
    private String mimeType;

    @Column(name = "doc")
    private byte[] docBytes;

    @Column(name = "tg_user_id", nullable = false)
    private int tgUserId;

    @Column(name = "msg", nullable = false)
    private String msg;
    @Column(name = "hash", nullable = false)
    private String hash;

    @Override
    public String toString() {
        return this.getHash() + " " + this.getMsg();
    }
}
