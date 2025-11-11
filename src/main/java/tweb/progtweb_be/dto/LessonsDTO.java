package tweb.progtweb_be.dto;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;

public class LessonsDTO {

    private int lesson_id;

    private String nomeLesson;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime dataInizio;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime dataFine;

    private String description;

    private String room;

    private String creatore;


    public LessonsDTO() {}

    public LessonsDTO(int lesson_id,String nomeLesson, LocalDateTime dataInizio, LocalDateTime dataFine, String description, String room, String creatore) {
        this.lesson_id = lesson_id;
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

    public String getCreatore() {
        return creatore;
    }

    public void setCreatore(String creatore) {
        this.creatore = creatore;
    }

}
