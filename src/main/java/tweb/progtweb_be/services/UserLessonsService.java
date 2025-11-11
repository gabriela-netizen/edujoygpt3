package tweb.progtweb_be.services;

import org.springframework.stereotype.Service;
import tweb.progtweb_be.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserLessonsService {

    private UserLessonsRepository userLessonsRepository;

    private UsersRepository usersRepository;

    private LessonsRepository lessonRepository;


        public UserLessonsService(UserLessonsRepository userLessonsRepository,
                                  UsersRepository usersRepository,
                                  LessonsRepository lessonRepository) {
            this.userLessonsRepository = userLessonsRepository;
            this.usersRepository = usersRepository;
            this.lessonRepository = lessonRepository;
        }


    public void saveUserLesson(String username, int lesson_id){
        Users user = usersRepository.findByUsername(username);
        if (user == null) {
            throw new RuntimeException("Utente non trovato: " + username);
        }

        Lessons lesson = lessonRepository.findById(lesson_id)
                .orElseThrow(() -> new RuntimeException("Lezione non trovata"));

        UserLessons userLessons = new UserLessons(user, lesson, null);
        userLessonsRepository.save(userLessons);
    }


        public void deleteUserLesson(String username, int lesson_id){

            Users user = usersRepository.findByUsername(username);
            if (user == null) {
                throw new RuntimeException("Utente non trovato");
            }

            Lessons lesson=lessonRepository.findById(lesson_id).orElseThrow(()->new RuntimeException("Lezione non trovata"));

            List<UserLessons> ris = userLessonsRepository.findByUserAndLesson(user, lesson);

            if (ris.isEmpty()) {
                throw new RuntimeException("Relazione non trovata");
            }

            userLessonsRepository.deleteAll(ris);


        }

    public List<String> getLessonsbyUsername(String username) {
        Users user= usersRepository.findByUsername(username);
        if(user==null){
           throw new RuntimeException("Utente non trovato. Impossibile caricare lezioni");
        }
        List<String> lezioni=userLessonsRepository.findLessonsByUsername(username);

        return lezioni;

    }

    public List<String> getMultipleLessons(List<UserLessons> userLessonsList){
        List <String> lez= new ArrayList<>();

        for (UserLessons ul : userLessonsList) {
            lez.add(ul.getLesson().getNomeLesson());
        }
        return lez;
    }


}
