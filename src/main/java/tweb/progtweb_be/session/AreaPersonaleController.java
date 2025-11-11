package tweb.progtweb_be.session;


import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tweb.progtweb_be.dto.UserInfo;
import tweb.progtweb_be.persistence.Users;
import tweb.progtweb_be.persistence.UsersRepository;
import tweb.progtweb_be.services.UserLessonsService;
import tweb.progtweb_be.services.UsersService;


@RestController
@RequestMapping("/areapersonale")
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")

public class AreaPersonaleController {

        private final UsersRepository usersRepository;
        private UsersService usersService;
        private UserLessonsService userLessonsService;

        public AreaPersonaleController(UsersService usersService, UserLessonsService userLessonsService, UsersRepository usersRepository) {
                this.usersService = usersService;
                this.userLessonsService = userLessonsService;
                this.usersRepository = usersRepository;
        }

        @GetMapping
        public ResponseEntity<UserInfo> getUserInfo(HttpSession session) {
                String username = session.getAttribute("username").toString();
                Users user = usersRepository.findByUsername(username);

                if (user == null) {
                        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
                }

                UserInfo userInfo = new UserInfo();
                userInfo.setNome(user.getName());
                userInfo.setCognome(user.getSurname());
                userInfo.setEmail(user.getEmail());
                userInfo.setRole(user.getRole());
                userInfo.setBDay(user.getBDayDate());
               userInfo.setCorsi(userLessonsService.getLessonsbyUsername(user.getUsername()));

                return ResponseEntity.ok(userInfo);
        }
}

