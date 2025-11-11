package tweb.progtweb_be.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;



@Repository
public interface LessonsRepository extends JpaRepository<Lessons, Integer> {

    boolean existsByNomeLesson(String nomeLesson);

    Lessons findByNomeLesson(String nomeLesson);

    List<Lessons> findByDataInizioBetween(LocalDateTime dataInizio, LocalDateTime dataFine);



}
