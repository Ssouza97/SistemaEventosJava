import java.time.LocalDateTime;
import java.util.*;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final String DATA_FILE = "events.data";

    public static void main(String[] args) {
        System.out.println("=== Sistema de Eventos da Cidade ===");
        User user = createUser();
        EventRepository repo = new EventRepository(DATA_FILE);
        EventService service = new EventService(repo);

        boolean running = true;
        while (running) {
            menu();
            String op = sc.nextLine().trim();
            switch (op) {
                case "1": cadastrarEvento(service); break;
                case "2": listarEventos(service); break;
                case "3": participarEvento(service, user); break;
                case "4": verMeusEventos(user); break;
                case "5": cancelarParticipacao(user, service); break;
                case "6": listarFiltrado(service); break;
                case "0": running = false; break;
                default: System.out.println("Opção inválida.");
            }
        }
        System.out.println("Encerrando. Até logo!");
    }

    private static User createUser() {
        System.out.print("Seu nome: ");
        String nome = sc.nextLine().trim();
        System.out.print("Seu e-mail: ");
        String email = sc.nextLine().trim();
        System.out.print("Sua cidade: ");
        String cidade = sc.nextLine().trim();
        return new User(nome, email, cidade);
    }

    private static void menu() {
        System.out.println();
        System.out.println("1) Cadastrar evento");
        System.out.println("2) Listar eventos (ordenados por data)");
        System.out.println("3) Confirmar participação em um evento");
        System.out.println("4) Ver meus eventos confirmados");
        System.out.println("5) Cancelar participação");
        System.out.println("6) Consultas rápidas (agora, futuros, passados, por categoria)");
        System.out.println("0) Sair");
        System.out.print("Escolha: ");
    }

    private static void cadastrarEvento(EventService service) {
        try {
            System.out.print("Nome: ");
            String name = sc.nextLine().trim();
            System.out.print("Endereço: ");
            String address = sc.nextLine().trim();
            System.out.println("Categorias: " + Arrays.toString(EventCategory.values()));
            System.out.print("Categoria (ex: SHOW): ");
            EventCategory cat = EventCategory.valueOf(sc.nextLine().trim().toUpperCase());
            System.out.print("Data e hora (yyyy-MM-dd HH:mm): ");
            String dt = sc.nextLine().trim();
            var dateTime = java.time.LocalDateTime.parse(dt, Event.FORMATTER);
            System.out.print("Descrição: ");
            String desc = sc.nextLine().trim();

            Event e = new Event(name, address, cat, dateTime, desc);
            service.addEvent(e);
            System.out.println("Evento cadastrado!");
        } catch (Exception ex) {
            System.out.println("Falha ao cadastrar: " + ex.getMessage());
        }
    }

    private static void listarEventos(EventService service) {
        var all = service.listAll();
        if (all.isEmpty()) System.out.println("Nenhum evento cadastrado.");
        else all.forEach(System.out::println);
    }

    private static void participarEvento(EventService service, User user) {
        System.out.print("Digite o nome exato do evento: ");
        String name = sc.nextLine().trim();
        service.findByName(name).ifPresentOrElse(e -> {
            user.confirm(e);
            System.out.println("Participação confirmada em: " + e.getName());
        }, () -> System.out.println("Evento não encontrado."));
    }

    private static void verMeusEventos(User user) {
        if (user.getConfirmed().isEmpty()) {
            System.out.println("Você não confirmou nenhum evento.");
        } else {
            user.getConfirmed().forEach(System.out::println);
        }
    }

    private static void cancelarParticipacao(User user, EventService service) {
        System.out.print("Nome do evento para cancelar: ");
        String name = sc.nextLine().trim();
        var opt = service.findByName(name);
        if (opt.isPresent()) {
            user.cancel(opt.get());
            System.out.println("Participação cancelada.");
        } else {
            System.out.println("Evento não encontrado.");
        }
    }

    private static void listarFiltrado(EventService service) {
        var now = java.time.LocalDateTime.now();
        System.out.println("a) Acontecendo agora");
        System.out.println("b) Próximos eventos");
        System.out.println("c) Eventos que já ocorreram");
        System.out.println("d) Por categoria");
        System.out.print("Escolha: ");
        String ch = sc.nextLine().trim().toLowerCase();
        switch (ch) {
            case "a":
                var nowList = service.listHappeningNow(now);
                if (nowList.isEmpty()) System.out.println("Nenhum evento acontecendo agora.");
                else nowList.forEach(System.out::println);
                break;
            case "b":
                var up = service.listUpcoming(now);
                if (up.isEmpty()) System.out.println("Nenhum evento futuro cadastrado.");
                else up.forEach(System.out::println);
                break;
            case "c":
                var past = service.listPast(now);
                if (past.isEmpty()) System.out.println("Nenhum evento passado cadastrado.");
                else past.forEach(System.out::println);
                break;
            case "d":
                System.out.println("Categorias: " + Arrays.toString(EventCategory.values()));
                System.out.print("Categoria: ");
                try {
                    EventCategory cat = EventCategory.valueOf(sc.nextLine().trim().toUpperCase());
                    var list = service.findByCategory(cat);
                    if (list.isEmpty()) System.out.println("Sem eventos nessa categoria.");
                    else list.forEach(System.out::println);
                } catch (Exception e) {
                    System.out.println("Categoria inválida.");
                }
                break;
            default:
                System.out.println("Opção inválida.");
        }
    }
}