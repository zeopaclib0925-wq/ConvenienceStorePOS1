package pos;

public class admin extends User {

    public admin(int id, String username) {
        super(id, username, "ADMIN");
    }

    @Override
    public String getWelcomeMessage() {
        return "Welcome, Administrator " + getUsername();
    }
} 
