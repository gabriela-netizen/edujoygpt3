package tweb.progtweb_be.dto;

public class BannerForm {

    private String username;
    private String password;
    private String name;
    private String surname;
    private String email;
    private String bdaydate;


    public BannerForm() {
    };


    public BannerForm(String username, String password, String name, String surname, String email, String bdaydate) {
        this.username = username;
        this.password = password;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getBdaydate() {
        return bdaydate;
    }

    public void setBdaydate(String bdaydate) {
        this.bdaydate = bdaydate;
    }
}
