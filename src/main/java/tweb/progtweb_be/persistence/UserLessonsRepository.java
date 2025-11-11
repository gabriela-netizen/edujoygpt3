package tweb.progtweb_be.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserLessonsRepository extends JpaRepository<UserLessons, Integer> {


    List<UserLessons> findByUserUsername(String username);


    @Query("SELECT ul.lesson.nomeLesson FROM UserLessons ul WHERE ul.user.username = :username")
    List<String> findLessonsByUsername(@Param("username") String username);


    List<UserLessons> findByUserAndLesson(Users user, Lessons lesson);

    UserLessons findSingleByUserAndLesson(Users user, Lessons lesson);

    @Query("SELECT ul.user FROM UserLessons ul WHERE ul.lesson.lesson_id = :lesson_id")
    List<Users> findUserByLessonId(@Param("lesson_id") int lesson_id);

    boolean existsByUserAndLesson(Users user, Lessons lesson);



}
