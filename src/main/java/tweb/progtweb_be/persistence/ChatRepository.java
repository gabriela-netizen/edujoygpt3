package tweb.progtweb_be.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface ChatRepository extends JpaRepository<Chat,Integer>{

    Optional<Chat> findByMittenteAndDestinatario(String mittente, String destinatario);

    boolean existsByMittDest(String mittDest);
}
