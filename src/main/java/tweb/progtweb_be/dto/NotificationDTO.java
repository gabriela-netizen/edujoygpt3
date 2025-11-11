package tweb.progtweb_be.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import tweb.progtweb_be.persistence.NotificationType;

import java.time.LocalDateTime;

public class NotificationDTO {

    private int notif_id;

    private String message;

    private NotificationType type;

    private boolean read=false;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime timestamp;

    private int lesson_id;


    public NotificationDTO() {}


    public NotificationDTO(int notif_id, String message, NotificationType type, boolean read, LocalDateTime timestamp, int lesson_id) {
        this.notif_id = notif_id;
        this.message = message;
        this.type = type;
        this.read = read;
        this.timestamp = timestamp;
        this.lesson_id = lesson_id;

        }

        public int getNotif_id() {
        return notif_id;
        }

        public void setNotif_id(int notif_id) {
        this.notif_id = notif_id;
        }

        public String getMessage() {
        return message;

    }

    public void setMessage(String message) {
        this.message = message;
    }

    public NotificationType getType() {
        return type;
    }

    public void setType(NotificationType type) {
        this.type = type;
    }

    public boolean isRead() {
        return read;
    }

    public void setRead(boolean read) {
        this.read = read;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public int getLesson_id() {
        return lesson_id;
    }

    public void setLesson_id(int lesson_id) {
        this.lesson_id = lesson_id;
    }


}
