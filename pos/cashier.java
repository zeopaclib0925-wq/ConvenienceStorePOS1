package pos;

public class cashier extends User {

    public cashier(int id, String username) {
        super(id, username, "CASHIER");
    }

    @Override
    public String getWelcomeMessage() {
        return "Welcome, Cashier " + getusername();
    }
}
