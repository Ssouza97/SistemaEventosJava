import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

public class Event implements Comparable<Event> {
    private String name;
    private String address;
    private EventCategory category;
    private LocalDateTime dateTime;
    private String description;

    public static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public Event(String name, String address, EventCategory category, LocalDateTime dateTime, String description) {
        this.name = name;
        this.address = address;
        this.category = category;
        this.dateTime = dateTime;
        this.description = description;
    }

    public String getName() { return name; }
    public String getAddress() { return address; }
    public EventCategory getCategory() { return category; }
    public LocalDateTime getDateTime() { return dateTime; }
    public String getDescription() { return description; }

    public boolean isHappeningNow(LocalDateTime now) {
        // Consider event "occurring" within a 3-hour window starting at dateTime
        LocalDateTime end = dateTime.plusHours(3);
        return !now.isBefore(dateTime) && !now.isAfter(end);
    }

    public boolean isPast(LocalDateTime now) {
        return dateTime.isBefore(now);
    }

    @Override
    public int compareTo(Event other) {
        return this.dateTime.compareTo(other.dateTime);
    }

    public String toDataLine() {
        // CSV-safe by replacing newlines and commas in description
        String safeDesc = description.replace("\n", " ").replace(",", ";");
        return String.join("," ,
            escape(name), escape(address), category.name(), dateTime.format(FORMATTER), escape(safeDesc)
        );
    }

    public static Event fromDataLine(String line) {
        String[] parts = splitCsv(line, 5);
        String name = unescape(parts[0]);
        String address = unescape(parts[1]);
        EventCategory category = EventCategory.valueOf(parts[2]);
        LocalDateTime dt = LocalDateTime.parse(parts[3], FORMATTER);
        String desc = unescape(parts[4]);
        return new Event(name, address, category, dt, desc);
    }

    private static String escape(String s) {
        if (s.contains(",") || s.contains("\"") || s.contains("\n")) {
            s = s.replace("\"", "\\\\\"");

            return "\""+ s +"\"";
        }
        return s;
    }

    private static String unescape(String s) {
        s = s.trim();
        if (s.startsWith("\"") && s.endsWith("\"")) {
            s = s.substring(1, s.length() - 1).replace("\\", "\"");
        }
        return s;
    }

    private static String[] splitCsv(String line, int expected) {
        String[] out = new String[expected];
        int idx = 0;
        StringBuilder sb = new StringBuilder();
        boolean inQuotes = false;
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (c == '"') {
                inQuotes = !inQuotes;
                sb.append(c);
            } else if (c == ',' && !inQuotes) {
                out[idx++] = sb.toString();
                sb.setLength(0);
            } else {
                sb.append(c);
            }
        }
        out[idx] = sb.toString();
        return out;
    }

    @Override
    public String toString() {
        return String.format("[%s] %s - %s @ %s%n%s",
            category, name, address, dateTime.format(FORMATTER), description);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Event)) return false;
        Event event = (Event) o;
        return Objects.equals(name, event.name) &&
               Objects.equals(address, event.address) &&
               Objects.equals(dateTime, event.dateTime);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, address, dateTime);
    }
}