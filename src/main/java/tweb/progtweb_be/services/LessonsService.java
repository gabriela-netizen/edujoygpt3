package tweb.progtweb_be.services;

import org.springframework.stereotype.Service;
import tweb.progtweb_be.persistence.*;
import tweb.progtweb_be.dto.LessonsDTO;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class LessonsService {

    private final LessonsRepository lessonRepository;
    private final UserLessonsRepository userLessonsRepository;

    public LessonsService(LessonsRepository lessonRepository, UserLessonsRepository userLessonsRepository) {
        this.lessonRepository = lessonRepository;
        this.userLessonsRepository = userLessonsRepository;
    }



    public List<LessonsDTO> getLessonsByDate(LocalDateTime date) {


        LocalDateTime startOfDay = date.toLocalDate().atStartOfDay();


        LocalDateTime endOfDay = date.plusDays(1).toLocalDate().atStartOfDay().minusNanos(1);


        List<Lessons> lessons = lessonRepository.findByDataInizioBetween(startOfDay, endOfDay);

        return lessons.stream()
                .map(lesson -> new LessonsDTO(
                        lesson.getLesson_id(),
                        lesson.getNomeLesson(),
                        lesson.getDataInizio(),
                        lesson.getDataFine(),
                        lesson.getDescription(),
                        lesson.getRoom(),
                        lesson.getCreatore().getUsername()
                ))
                .collect(Collectors.toList());
    }

    public List<Users> getSubscribedStudents(int lesson_id){
        return userLessonsRepository.findUserByLessonId(lesson_id);
    }

    }