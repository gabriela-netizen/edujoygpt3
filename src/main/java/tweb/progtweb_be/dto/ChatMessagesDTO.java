package tweb.progtweb_be.dto;

import java.util.Date;

public class ChatMessagesDTO {

    private String mittenteId;
    private String destinatarioId;
    private String content;
    private Date timestamp;

    public ChatMessagesDTO(){}

    public ChatMessagesDTO(String mittenteId, String destinatarioId, String content, Date timestamp) {
        this.mittenteId = mittenteId;
        this.destinatarioId = destinatarioId;
        this.content = content;
        this.timestamp = timestamp;
    }

    public String getMittenteId() {
        return mittenteId;
    }

    public void setMittenteId(String mittenteId) {
        this.mittenteId = mittenteId;
    }

    public String getDestinatarioId() {
        return destinatarioId;
    }

    public void setDestinatarioId(String destinatarioId) {
        this.destinatarioId = destinatarioId;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Date getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Date timestamp) {
        this.timestamp = timestamp;
    }
}
