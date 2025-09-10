import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.time.LocalDateTime;

public class EventRepository {
    private final Path filePath;

    public EventRepository(String fileName) {
        this.filePath = Paths.get(fileName);
    }

    public List<Event> loadAll() {
        List<Event> events = new ArrayList<>();
        if (!Files.exists(filePath)) return events;
        try (BufferedReader br = Files.newBufferedReader(filePath)) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                try {
                    events.add(Event.fromDataLine(line));
                } catch (Exception ex) {
                    System.err.println("Linha inválida em events.data: " + line);
                }
            }
        } catch (IOException e) {
            System.err.println("Erro lendo arquivo: " + e.getMessage());
        }
        Collections.sort(events);
        return events;
    }

    public void saveAll(List<Event> events) {
        try (BufferedWriter bw = Files.newBufferedWriter(filePath)) {
            for (Event e : events) {
                bw.write(e.toDataLine());
                bw.newLine();
            }
        } catch (IOException e) {
            System.err.println("Erro escrevendo arquivo: " + e.getMessage());
        }
    }
}