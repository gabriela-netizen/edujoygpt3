package tweb.progtweb_be.dto;

import org.springframework.cglib.core.Local;

import java.time.LocalDateTime;

public class UsersDTOStatus {
    private String nome;
    private LocalDateTime lastSeen;

    public UsersDTOStatus() {}

    public UsersDTOStatus(String nome, LocalDateTime lastSeen) {
        this.nome = nome;
        this.lastSeen = lastSeen;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public LocalDateTime getLastSeen() {
        return lastSeen;
    }

    public void setLastSeen(LocalDateTime lastSeen) {
        this.lastSeen = lastSeen;
    }

}