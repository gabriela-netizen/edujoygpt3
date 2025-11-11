package tweb.progtweb_be.persistence;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(
        name = "chat",
        uniqueConstraints = @UniqueConstraint(columnNames = {"mittente", "destinatario"})
)
public class Chat {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    @Column(name="mittDest")
    private String mittDest;

    @Column(name="mittente")
    private String mittente;

    @Column(name="destinatario")
    private String destinatario;

    @OneToMany(mappedBy = "chat")
    private List<ChatMessages> messages;



    public Chat() {}

    public Chat(int id, String mittDest, String mittente, String destinatario) {
        this.id = id;
        this.mittDest = mittDest;
        this.mittente = mittente;
        this.destinatario = destinatario;

    }

    public String getChatMittDest() {
        return mittDest;
    }

    public void setChatMittDest(String mittDest) {
        this.mittDest = mittDest;
    }

    public String getMittente() {
        return mittente;
    }

    public void setMittente(String mittente) {
        this.mittente = mittente;
    }

    public String getDestinatario() {
        return destinatario;
    }

    public void setDestinatario(String destinatario) {
        this.destinatario = destinatario;
    }
}
