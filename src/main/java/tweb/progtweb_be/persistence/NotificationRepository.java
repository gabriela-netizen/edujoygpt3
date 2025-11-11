package tweb.progtweb_be.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, Integer> {


    List<Notification> findByUserLesson_User_Username(String username);

    @Query("SELECT n FROM Notification n WHERE n.notif_id = :notif_id")
    Notification findByNotif_Id(@Param("notif_id") int notif_id);


    Notification save(Notification notification);
}
