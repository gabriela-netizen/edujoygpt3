package tweb.progtweb_be.dto;

import java.util.List;
import tweb.progtweb_be.persistence.Lessons;

public class UserInfo {
    private String nome;
    private String cognome;
    private String email;
    private String role;
    private String bday;
    private List<String> corsi;

    public UserInfo() {}

    public UserInfo(String nome, String cognome,String email,String role, String bday, List<String> corsi) {
        this.nome = nome;
        this.cognome = cognome;
        this.email = email;
        this.role = role;
        this.bday = bday;
        this.corsi = corsi;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCognome() {
        return cognome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getBDay() {
        return bday;
    }

    public void setBDay(String bday) {
        this.bday = bday;
    }

    public List<String> getCorsi() {
        return corsi;
    }

    public void setCorsi(List<String> corsi) {
        this.corsi = corsi;
    }



}
