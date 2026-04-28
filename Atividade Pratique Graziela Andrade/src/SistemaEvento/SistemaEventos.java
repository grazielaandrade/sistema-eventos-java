package SistemaEvento;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class SistemaEventos {
    private static List<Evento> eventos = new ArrayList<>();
    private static Usuario usuario;
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        eventos = Persistencia.carregarEventos();
        cadastrarUsuario();

        int opcao;
        do {
            menu();
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1 -> cadastrarEvento();
                case 2 -> listarEventos();
                case 3 -> participarEvento();
                case 4 -> usuario.listarEventosConfirmados();
                case 5 -> cancelarParticipacao();
                case 0 -> Persistencia.salvarEventos(eventos);
            }
        } while (opcao != 0);
    }

    private static void menu() {
        System.out.println("\n1 - Cadastrar Evento");
        System.out.println("2 - Listar Eventos");
        System.out.println("3 - Participar");
        System.out.println("4 - Meus Eventos");
        System.out.println("5 - Cancelar Participação");
        System.out.println("0 - Sair");
    }

    private static void cadastrarUsuario() {
        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Cidade: ");
        String cidade = scanner.nextLine();

        usuario = new Usuario(1, nome, email, cidade);
    }

    private static void cadastrarEvento() {
        try {
            System.out.print("Nome: ");
            String nome = scanner.nextLine();

            System.out.print("Endereço: ");
            String endereco = scanner.nextLine();

            System.out.print("Categoria (FESTA, ESPORTIVO, SHOW, CULTURAL): ");
            Categoria categoria = Categoria.valueOf(scanner.nextLine().toUpperCase());

            System.out.print("Data (dd/MM/yyyy HH:mm): ");
            String dataStr = scanner.nextLine();

            LocalDateTime data = LocalDateTime.parse(dataStr,
                    DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));

            System.out.print("Descrição: ");
            String desc = scanner.nextLine();

            Evento evento = new Evento(eventos.size() + 1, nome, endereco, categoria, data, desc);
            eventos.add(evento);

        } catch (Exception e) {
            System.out.println("Erro no cadastro.");
        }
    }

    private static void listarEventos() {
        eventos.sort(Comparator.comparing(Evento::getDataHora));

        for (Evento e : eventos) {
            e.exibir();

            if (e.estaOcorrendoAgora()) {
                System.out.println("🔥 Acontecendo agora!");
            } else if (e.jaOcorreu()) {
                System.out.println("⚠ Já ocorreu");
            } else {
                System.out.println("⏳ Evento futuro");
            }
        }
    }

    private static void participarEvento() {
        listarEventos();
        System.out.print("ID do evento: ");
        int id = scanner.nextInt();

        eventos.stream()
                .filter(e -> e.getId() == id)
                .findFirst()
                .ifPresent(usuario::participarEvento);
    }

    private static void cancelarParticipacao() {
        System.out.print("ID do evento para cancelar: ");
        int id = scanner.nextInt();

        eventos.stream()
                .filter(e -> e.getId() == id)
                .findFirst()
                .ifPresent(usuario::cancelarEvento);
    }
}
