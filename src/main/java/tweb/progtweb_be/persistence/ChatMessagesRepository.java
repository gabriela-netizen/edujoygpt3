package tweb.progtweb_be.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ChatMessagesRepository extends JpaRepository<ChatMessages,String>{

    List<ChatMessages> findByStringId(String chatId);

}
