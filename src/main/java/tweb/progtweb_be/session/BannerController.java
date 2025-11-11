package tweb.progtweb_be.session;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tweb.progtweb_be.dto.BannerForm;
import tweb.progtweb_be.persistence.Users;
import tweb.progtweb_be.persistence.UsersRepository;
import tweb.progtweb_be.services.BannerService;
import tweb.progtweb_be.services.UsersService;

@RestController
@RequestMapping("/banner")
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
public class BannerController {

    private final UsersRepository usersRepository;
    private final UsersService usersService;
    private BannerService bannerService;

    public BannerController(UsersRepository usersRepository, UsersService usersService, BannerService bannerService) {
        this.usersRepository = usersRepository;
        this.usersService = usersService;
        this.bannerService = bannerService;
    }

    @PostMapping
    public ResponseEntity<String> handleFormSubmission(@RequestBody BannerForm form) {
        if(usersService.isUsernameAvailable(form.getUsername())){
            Users new_user = new Users();
            new_user.setUsername(form.getUsername());
            new_user.setPassword(form.getPassword());
            new_user.setRole("alunno");
            new_user.setName(form.getName());
            new_user.setSurname(form.getSurname());
            new_user.setEmail(form.getEmail());
            new_user.setBDayDate(form.getBdaydate());
            usersRepository.save(new_user);
            return ResponseEntity.status(HttpStatus.CREATED).build();
        }else{
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
    }
}
