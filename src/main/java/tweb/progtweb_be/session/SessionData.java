package tweb.progtweb_be.session;

public class SessionData {
    private final String username;
    private final String ruolo;
    private final String message;

    public SessionData(String cookieId,String ruolo, String message) {
        this.username = cookieId;
        this.ruolo = ruolo;
        this.message = message;
    }

    public String getUsername() {
        return username;
    }

    public String getMessage() {
        return message;
    }

    public String getRuolo() {
        return ruolo;
    }
}
