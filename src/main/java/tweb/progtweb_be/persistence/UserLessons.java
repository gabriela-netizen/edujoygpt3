package tweb.progtweb_be.persistence;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;


@Entity
@Table(name="user_lessons")

public class UserLessons {

    @Id
    @GeneratedValue(strategy=GenerationType.AUTO)
    private int id;

    @ManyToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name="username", referencedColumnName = "username", nullable = false)
    private Users user;

    @ManyToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name="lesson_id", referencedColumnName = "lesson_id", nullable = false)
    private Lessons lesson;

    @OneToMany(mappedBy = "userLesson", cascade = CascadeType.ALL)
    private List<Notification> notifications = new ArrayList<>();

    public UserLessons() {}

    public UserLessons(Users user, Lessons lesson, List<Notification> notifications) {
        this.user = user;
        this.lesson = lesson;
        this.notifications = notifications;

    }

    public Users getUser() {
        return user;
    }

    public void setUser(Users user) {
        this.user = user;
    }

    public Lessons getLesson() {
        return lesson;
    }

    public void setLesson(Lessons lesson) {
        this.lesson = lesson;
    }

    public List<Notification> getNotifications() {
        return notifications;
    }

    public void setNotifications(List<Notification> notifications) {
        this.notifications = notifications;
    }

}
