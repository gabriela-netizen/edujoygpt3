package tweb.progtweb_be.session;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tweb.progtweb_be.persistence.Users;
import tweb.progtweb_be.persistence.UsersRepository;
import tweb.progtweb_be.services.UsersService;

import java.time.LocalDateTime;


@RestController
@RequestMapping("/session")
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
public class LoginController {

    private final UsersService usersService;
    private final UsersRepository usersRepository;

    LoginController(UsersService usersService, UsersRepository usersRepository) {
        this.usersService = usersService;
        this.usersRepository = usersRepository;
    }


    @PostMapping("/login")
    public ResponseEntity<SessionData> login(HttpSession session, @RequestBody LoginRequest loginRequest) {

        String username = loginRequest.getUsername();
        String password = loginRequest.getPassword();


        String existingUser = (String) session.getAttribute("username");

        if (existingUser != null) {
            if (username.equals(existingUser)) {
                return ResponseEntity.ok(new SessionData(username,(String) session.getAttribute("ruolo") ,
                        "Già effettuato login"));
            }
            return ResponseEntity.badRequest().body(new SessionData("", "" ,
                    "Già autenticato tramite diverso utente"));
        }
        Users user = usersService.getUser(username);
        if(user == null) {
            return ResponseEntity.status(404).body(new SessionData("","", "Utente non trovato"));
        }
        boolean auth= usersService.checkCredentials(username, password);
        if(!auth){
            return ResponseEntity.status(401).body(new SessionData("", "","Username o password errati"));
        }

        session.setAttribute("username", username);
        session.setAttribute("ruolo",user.getRole());
        session.setAttribute("Users", user);
        user.setLastSeen(LocalDateTime.now());
        usersRepository.save(user);

        return ResponseEntity.ok(new SessionData(username,user.getRole(),"Login effettuato"));
    }

    @GetMapping("/logout")
    public ResponseEntity<SessionData> invalidate(HttpSession session) {
        String existingUser = (String) session.getAttribute("username");
        if (existingUser == null) {
            return ResponseEntity.ok(new SessionData("","",
                    "Nessun utente autenticato"));
        }
        Users user = usersService.getUser(existingUser);

        session.invalidate();
        return ResponseEntity.ok(new SessionData("","",
                "Logout effettuato"));
    }


}


