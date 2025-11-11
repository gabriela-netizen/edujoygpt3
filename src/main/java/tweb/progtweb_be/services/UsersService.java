package tweb.progtweb_be.services;

import org.springframework.stereotype.Service;
import tweb.progtweb_be.dto.UserInfo;
import tweb.progtweb_be.dto.UsersDTOStatus;
import tweb.progtweb_be.persistence.Lessons;
import tweb.progtweb_be.persistence.UserLessonsRepository;
import tweb.progtweb_be.persistence.Users;
import tweb.progtweb_be.persistence.UsersRepository;
import tweb.progtweb_be.persistence.UserLessons;
import tweb.progtweb_be.persistence.UserLessonsRepository;


import java.time.LocalDateTime;
import java.util.List;

@Service
public class UsersService {
    private final UsersRepository userRepository;
    private final UserLessonsRepository userLessonsRepository;

    public UsersService(UsersRepository userRepository, UserLessonsRepository userLessonsRepository) {
        this.userRepository = userRepository;
        this.userLessonsRepository = userLessonsRepository;
    }

    public void init() {
        userRepository.save(new Users("Marco","123","alunno","Marco","Bicerin","MarcoB@gmail.it","12-06-2015"));
        userRepository.save(new Users("Gianna","789","insegnante","Gianna","Giannini","GiannaGianna@gmail.it","15-02-1983"));
        userRepository.save(new Users("Lara","456","alunno","Lara","Javis","LaraJ@gmail.it","06-04-2008"));

    }

    public boolean userDoesNotExist(String username) {
        return !this.userRepository.existsById(username);
    }

    public boolean checkCredentials(String username, String password) {
        return this.userRepository.existsByUsernameAndPassword(username, password);
    }

    public Users getUser(String username) {

        return this.userRepository.findByUsername(username);
    }


    public String getRole(String role) {

        return this.userRepository.existsById(role) ? "alunno" : "insegnante";
    }

    public boolean authenticate(String username, String password) {
        Users user = userRepository.findByUsername(username);

        if (!user.getUsername().equals(username)) {
            throw new RuntimeException("Utente non esiste");}
        if (!user.getPassword().equals(password)) {
            throw new RuntimeException("La password non è corretta");
        }
        return true;
    }

    public UserInfo getUserInfo(String username) {
        Users user = userRepository.findByUsername(username);
        if(user==null) {
            throw new RuntimeException("Utente non esiste");
        }

        List<UserLessons> userLessons = userLessonsRepository.findByUserUsername(username);
        List<String> lezioni=userLessonsRepository.findLessonsByUsername(username);


        return new UserInfo(
                user.getName(),
                user.getSurname(),
                user.getEmail(),
                user.getRole(),
                user.getBDayDate().toString(),
                lezioni
        );
    }

    public UsersDTOStatus convertToDTO(Users user) {
        UsersDTOStatus dto = new UsersDTOStatus();
        dto.setNome(user.getUsername());
        dto.setLastSeen(user.getLastSeen());
        return dto;
    }


    public UsersDTOStatus updateLastSeen(String username) {
        Users user = userRepository.findByUsername(username);
        if (user != null) {
            System.out.println("Aggiorno lastSeen per utente: " + username);
            user.setLastSeen(LocalDateTime.now());
            userRepository.save(user);

            return convertToDTO(user);
        }
        return null;
    }


    public void saveUser(Users user) {
        userRepository.save(user);
    }

    public boolean isUsernameAvailable(String username) {
        return !userRepository.existsByUsername(username);
    }

}