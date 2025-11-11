package tweb.progtweb_be;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {"tweb.progtweb_be", "WebSocket"})
public class EduJoy {

    public static void main(String[] args) {

        SpringApplication.run(EduJoy.class, args);
    }

}
