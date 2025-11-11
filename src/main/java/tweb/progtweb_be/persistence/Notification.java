package tweb.progtweb_be.persistence;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "notification")
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "notif_id", nullable = false)
    private int notif_id;

    @Column(name="message")
    private String message;

    @Column(name="type")
    private NotificationType type;

    @Column(name="read")
    private boolean read = false;

    @Column(name="timestamp")
    private LocalDateTime timestamp;

    @ManyToOne
    @JoinColumn(name = "id")
    private UserLessons userLesson;


    public Notification()  {}


    public Notification(int notif_id, String message, NotificationType type, boolean read ,LocalDateTime timestamp, UserLessons userLesson) {
        this.notif_id = notif_id;
        this.message = message;
        this.type = type;
        this.read = read;
        this.timestamp = timestamp;
        this.userLesson = userLesson;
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

    public UserLessons getUserLesson() {
        return userLesson;
    }

    public void setUserLesson(UserLessons userLesson) {
        this.userLesson = userLesson;
    }
}
