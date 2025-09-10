import java.util.HashSet;
import java.util.Set;

public class User {
    private String name;
    private String email;
    private String city;
    private Set<Event> confirmed = new HashSet<>();

    public User(String name, String email, String city) {
        this.name = name;
        this.email = email;
        this.city = city;
    }

    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getCity() { return city; }

    public void confirm(Event e) { confirmed.add(e); }
    public void cancel(Event e) { confirmed.remove(e); }
    public Set<Event> getConfirmed() { return confirmed; }
}