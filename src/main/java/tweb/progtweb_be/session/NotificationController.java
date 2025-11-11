package tweb.progtweb_be.session;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import tweb.progtweb_be.dto.NotificationDTO;
import tweb.progtweb_be.persistence.Notification;
import tweb.progtweb_be.services.NotificationService;
import tweb.progtweb_be.persistence.NotificationRepository;

import java.util.List;


@RestController
@RequestMapping("/notifications")
public class NotificationController {

    private NotificationService service;
    private NotificationRepository notificationRepository;

    public NotificationController(NotificationService service, NotificationRepository notificationRepository) {
        this.service = service;
        this.notificationRepository = notificationRepository;
    }

    @GetMapping("/{username}")
    public List<NotificationDTO> getUserNotifications(@PathVariable String username) {
        return service.getNotificationsByUser(username);
    }



    @PostMapping("/{notif_id}/read")
    public ResponseEntity<String> markAsRead(@PathVariable int notif_id) {
        Notification n = notificationRepository.findByNotif_Id(notif_id);
        if (n == null) return ResponseEntity.notFound().build();

        n.setRead(true);
        notificationRepository.save(n);
        return ResponseEntity.ok("Notifica segnata come letta");
    }

}
