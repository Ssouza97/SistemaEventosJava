import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

public class EventService {
    private final List<Event> events;
    private final EventRepository repo;

    public EventService(EventRepository repo) {
        this.repo = repo;
        this.events = new ArrayList<>(repo.loadAll());
    }

    public void addEvent(Event e) {
        events.add(e);
        Collections.sort(events);
        repo.saveAll(events);
    }

    public List<Event> listAll() {
        Collections.sort(events);
        return new ArrayList<>(events);
    }

    public List<Event> listUpcoming(LocalDateTime now) {
        return events.stream()
            .filter(e -> !e.isPast(now))
            .sorted()
            .collect(Collectors.toList());
    }

    public List<Event> listHappeningNow(LocalDateTime now) {
        return events.stream().filter(e -> e.isHappeningNow(now)).collect(Collectors.toList());
    }

    public List<Event> listPast(LocalDateTime now) {
        return events.stream().filter(e -> e.isPast(now)).collect(Collectors.toList());
    }

    public List<Event> findByCategory(EventCategory c) {
        return events.stream().filter(e -> e.getCategory() == c).collect(Collectors.toList());
    }

    public Optional<Event> findByName(String name) {
        return events.stream().filter(e -> e.getName().equalsIgnoreCase(name)).findFirst();
    }
}