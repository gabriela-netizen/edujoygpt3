package tweb.progtweb_be.services;

import org.springframework.stereotype.*;
import tweb.progtweb_be.dto.NotificationDTO;
import tweb.progtweb_be.persistence.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class NotificationService {


    private final NotificationRepository notificationRepository;

    public NotificationService(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    public List<NotificationDTO> getNotificationsByUser(String username) {
        return notificationRepository.findByUserLesson_User_Username(username)
                .stream()
                .map(n -> new NotificationDTO(
                        n.getNotif_id(),
                        n.getMessage(),
                        n.getType(),
                        n.isRead(),
                        n.getTimestamp(),
                        n.getUserLesson().getLesson().getLesson_id()
                ))
                .collect(Collectors.toList());
    }


    public void markAsRead(int notif_id) {
        Notification notification = notificationRepository.findByNotif_Id(notif_id);

            notification.setRead(true);
            notificationRepository.save(notification);

    }

    public void createNotification(Lessons lesson, String message, NotificationType type) {
        for (UserLessons ul : lesson.getUserLessons()) {
            Notification notif = new Notification();
            notif.setMessage(message);
            notif.setType(type);
            notif.setRead(false);
            notif.setTimestamp(LocalDateTime.now());
            notif.setUserLesson(ul);
            notificationRepository.save(notif);
        }

    }


}
