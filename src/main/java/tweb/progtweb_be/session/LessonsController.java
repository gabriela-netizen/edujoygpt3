package tweb.progtweb_be.session;

import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import tweb.progtweb_be.persistence.*;
import tweb.progtweb_be.services.LessonsService;
import tweb.progtweb_be.dto.LessonsDTO;
import tweb.progtweb_be.services.NotificationService;
import tweb.progtweb_be.services.UserLessonsService;
import tweb.progtweb_be.services.UsersService;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.stream.Collectors;


@RestController
@RequestMapping("/lessons")
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
    public class LessonsController {

    private final UsersService usersService;
    private final LessonsRepository lessonsRepository;
    private final UsersRepository usersRepository;
    private final LessonsService lessonService;
    private final UserLessonsRepository userLessonsRepository;
    private final UserLessonsService userLessonsService;
    private final NotificationService notificationService;

    public LessonsController(UsersService usersService, LessonsRepository lessonsRepository, LessonsService lessonService, UsersRepository usersRepository, UserLessonsRepository userLessonsRepository,
                             UserLessonsService userLessonsService, NotificationService notificationService) {
            this.usersService = usersService;
            this.lessonsRepository = lessonsRepository;
            this.lessonService = lessonService;
            this.usersRepository = usersRepository;
            this.userLessonsRepository = userLessonsRepository;
            this.userLessonsService = userLessonsService;
            this.notificationService = notificationService;

    }


    @GetMapping("/byDate")
    public List<LessonsDTO> getLessonsByDate(@RequestParam String date) {
        try {
           
            DateTimeFormatter dtf = DateTimeFormatter.ISO_DATE_TIME;
            LocalDateTime parsedDateTime = LocalDateTime.parse(date, dtf);

            return lessonService.getLessonsByDate(parsedDateTime);
        } catch (DateTimeParseException e) {
            try {
                DateTimeFormatter df = DateTimeFormatter.ISO_DATE;
                LocalDate parsedDate = LocalDate.parse(date, df);
                return lessonService.getLessonsByDate(parsedDate.atStartOfDay());
            }

            catch (DateTimeParseException ex) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Formato data non valido");
            }
        }
    }

    @PostMapping("/addLesson")
        public ResponseEntity<String> addLesson(@RequestBody Lessons lesson, HttpSession session){
           String ruoloUtente = session.getAttribute("ruolo").toString();
            String username = session.getAttribute("username").toString();

           Users creatore = usersRepository.findByUsername(username);

            try{
                if(ruoloUtente.equals("insegnante")) {
                        lesson.setCreatore(creatore);
                    lessonsRepository.save(lesson);
                }
                else{
                        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
                }
            } catch (Exception e) {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
            }
            return ResponseEntity.ok().build();
        }

        @PostMapping("/modifyLesson")
        public ResponseEntity<String> modifyLesson(@RequestBody Lessons lesson, HttpSession session){
            String ruoloUtente = session.getAttribute("ruolo").toString();
            try{
                if(ruoloUtente.equals("insegnante")) {
                    Lessons toBeMod = lessonsRepository.findById(lesson.getLesson_id()).orElse(null);
                    if(toBeMod != null) {
                        toBeMod.setNomeLesson(lesson.getNomeLesson());
                        toBeMod.setDataInizio(lesson.getDataInizio());
                        toBeMod.setDataFine(lesson.getDataFine());
                        toBeMod.setDescription(lesson.getDescription());
                        toBeMod.setRoom(lesson.getRoom());
                        lessonsRepository.save(toBeMod);
                        System.out.println("Ricevuto: " + lesson);


                        notificationService.createNotification(toBeMod, "La lezione "+ toBeMod.getNomeLesson() +" è stata modificata", NotificationType.LEZIONE_MODIFICATA);


                    }else{
                        return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
                    }

                }else{
                    return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
                }
            }catch (Exception e) {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
            }
            return ResponseEntity.ok().build();
        }


        @PostMapping("/deleteLesson")
        public ResponseEntity<String> deleteLesson(@RequestBody LessonsDTO dto, HttpSession session){
        String ruoloUtente = session.getAttribute("ruolo").toString();
            String username = session.getAttribute("username").toString();
            Users creatore = usersRepository.findByUsername(username);
            Lessons recuperata = lessonsRepository.findById(dto.getLesson_id()).orElse(null);

            try{
                if(recuperata != null &&
                        ruoloUtente.equals("insegnante") &&
                        recuperata.getCreatore() != null &&
                        recuperata.getCreatore().equals(creatore)) {

                    lessonsRepository.delete(recuperata);
                    notificationService.createNotification(recuperata, "La lezione " + recuperata.getNomeLesson() +" è stata cancellata", NotificationType.LEZIONE_CANCELLATA);

                }else{
                    return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
                }
        }catch(Exception e) {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
            }
            return ResponseEntity.ok().build();
        }


    @PostMapping("/subscribeToLesson")
    public ResponseEntity<String> subscribeToLesson(@RequestBody LessonsDTO dto, HttpSession session) {
        String ruoloUtente = (String) session.getAttribute("ruolo");
        String username = (String) session.getAttribute("username");

        try {
            if ("alunno".equals(ruoloUtente)) {
                Users utente = usersRepository.findByUsername(username);
                if (utente == null) {
                    return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Utente non trovato");
                }

                Lessons lessons = lessonsRepository.findById(dto.getLesson_id()).orElse(null);
                if (lessons == null) {
                    return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Lezione non trovata");
                }

                if (userLessonsRepository.existsByUserAndLesson(utente, lessons)) {
                    return ResponseEntity.status(HttpStatus.CONFLICT).body("Sei già iscritto a questa lezione");
                }

                UserLessons userLesson = new UserLessons();
                userLesson.setUser(utente);
                userLesson.setLesson(lessons);
                userLessonsRepository.save(userLesson);

            } else {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Non autorizzato");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Errore interno");
        }
        return ResponseEntity.ok("Iscrizione avvenuta con successo");
    }


    @PostMapping("/unsubscribeToLesson")
    public ResponseEntity<String> unsubscribeToLesson(@RequestBody LessonsDTO dto, HttpSession session) {
        String ruoloUtente = (String) session.getAttribute("ruolo");
        String username = (String) session.getAttribute("username");

        try {
            if (!"alunno".equals(ruoloUtente)) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Non autorizzato");
            }

            Users utente = usersRepository.findByUsername(username);
            if (utente == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Utente non trovato");
            }

            Lessons lessons = lessonsRepository.findById(dto.getLesson_id()).orElse(null);
            if (lessons == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Lezione non trovata");
            }

            UserLessons daRim = userLessonsRepository.findSingleByUserAndLesson(utente, lessons);
            if (daRim == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Iscrizione non trovata");
            }

            userLessonsRepository.delete(daRim);

            return ResponseEntity.ok("Disiscrizione avvenuta con successo");

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Errore interno");
        }
    }



    @GetMapping("/paginacorso")
            public ResponseEntity<List<LessonsDTO>> getCorsiPersonali(HttpSession session){
                String username = session.getAttribute("username").toString();
                Users u = usersRepository.findByUsername(username);
                    List<LessonsDTO> lessonsDTO = u.getUserLessons()
                            .stream()
                            .map(ul -> new LessonsDTO(
                                    ul.getLesson().getLesson_id(),
                                    ul.getLesson().getNomeLesson(),
                                    ul.getLesson().getDataInizio(),
                                    ul.getLesson().getDataFine(),
                                    ul.getLesson().getDescription(),
                                    ul.getLesson().getRoom(),
                                    ul.getLesson().getCreatore().getName() + " " + ul.getLesson().getCreatore().getSurname()
                            ))
                            .collect(Collectors.toList());
                return ResponseEntity.ok(lessonsDTO);

            }

    }


