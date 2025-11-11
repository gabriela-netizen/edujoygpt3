package tweb.progtweb_be.persistence;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


@Entity
@Table(name="Lessons")
public class Lessons {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonProperty("lesson_id")
    private int lesson_id;

    @Column(name="nome_lesson",nullable = false)
    private String nomeLesson;

    @Column(name="data_inizio",nullable = false)
    private LocalDateTime dataInizio;

    @Column(name="data_fine",nullable = false)
    private LocalDateTime dataFine;

    @Column(name="description")
    private String description;

    @Column(name="room", nullable = false)
    private String room;

    @ManyToOne
    @JoinColumn(name = "creatore", referencedColumnName = "username", nullable = false)
    private Users creatore;

    @OneToMany(mappedBy = "lesson", cascade = CascadeType.REMOVE, orphanRemoval = true)
    private List<UserLessons> userLessons = new ArrayList<>();

   

    public Lessons() {}


public Lessons(String nomeLesson, LocalDateTime dataInizio, LocalDateTime dataFine,String description,String room, Users creatore) {
    this.nomeLesson = nomeLesson;
    this.dataInizio = dataInizio;
    this.dataFine = dataFine;
    this.description = description;
    this.room = room;
    this.creatore = creatore;
}

public int getLesson_id() {
        return lesson_id;
}

public String getNomeLesson() {
        return nomeLesson;
}

public void setNomeLesson(String nomeLesson) {
        this.nomeLesson = nomeLesson;

}
    public LocalDateTime getDataInizio() {
        return dataInizio;
    }

    public void setDataInizio(LocalDateTime dataInizio) {
        this.dataInizio = dataInizio;
    }

    public LocalDateTime getDataFine() {
        return dataFine;
}

    public void setDataFine(LocalDateTime dataFine) {
        this.dataFine = dataFine;
}

    public String getDescription() {
        return description;
}

    public void setDescription(String description) {
        this.description = description;
}

    public String getRoom() {
    return room;
    }

    public void setRoom(String room) {
    this.room = room;
    }

    public Users getCreatore() {
        return creatore;
}

    public void setCreatore(Users creatore) {
        this.creatore = creatore;
}

    public List<UserLessons> getUserLessons() {
        return userLessons;
    }

    public void setUserLessons(List<UserLessons> userLessons) {
        this.userLessons = userLessons;
    }
}
