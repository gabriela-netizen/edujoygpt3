package tweb.progtweb_be.persistence;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.ArrayList;


@Entity
@Table(name = "users")
public class Users {
    @Id
    @Column(name = "username", unique = true, nullable = false)
    private String username;

    @Column(name = "password")
    private String password;

    @Column(name = "role")
    private String role;

    @Column(name="name")
    private String name;

    @Column(name="surname")
    private String surname;

    @Column(name="email")
    private String email;

   @Column(name="bdaydate")
   private String bdaydate;

   @Column(name="last_seen")
   private LocalDateTime lastSeen;

   @OneToMany( cascade = CascadeType.REMOVE, mappedBy = "user", fetch = FetchType.EAGER,orphanRemoval = true)
   private List<UserLessons> userLessons = new ArrayList<>();


    public Users() {}

    public Users(String username, String password,String role, String name, String surname, String email, String bdaydate) {
        this.username = username;
        this.password = password;
        this.role = role;
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.bdaydate = bdaydate;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getEmail(){
        return email;
    }

    public void setEmail(String email){
        this.email = email;
    }

    public String getBDayDate() {

        return bdaydate;
    }

    public void setBDayDate(String bDayDate) {
        this.bdaydate = bDayDate;
    }

    public LocalDateTime getLastSeen() {
        return lastSeen;
    }

    public void setLastSeen(LocalDateTime lastSeen) {
        this.lastSeen = lastSeen;
    }

    public List<UserLessons> getUserLessons() {
        return userLessons;
    }

    public void setUserLessons(List<UserLessons> userLessons) {
        this.userLessons = userLessons;
    }

}

