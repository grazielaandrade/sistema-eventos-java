package SistemaEvento;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Evento {
    private int id;
    private String nome;
    private String endereco;
    private Categoria categoria;
    private LocalDateTime dataHora;
    private String descricao;

    public Evento(int id, String nome, String endereco, Categoria categoria, LocalDateTime dataHora, String descricao) {
        this.id = id;
        this.nome = nome;
        this.endereco = endereco;
        this.categoria = categoria;
        this.dataHora = dataHora;
        this.descricao = descricao;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public LocalDateTime getDataHora() { return dataHora; }

    public String toFileString() {
        return id + ";" + nome + ";" + endereco + ";" + categoria + ";" + dataHora + ";" + descricao;
    }

    public static Evento fromFileString(String linha) {
        String[] partes = linha.split(";");
        return new Evento(
                Integer.parseInt(partes[0]),
                partes[1],
                partes[2],
                Categoria.valueOf(partes[3]),
                LocalDateTime.parse(partes[4]),
                partes[5]
        );
    }

    public void exibir() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        System.out.println("ID: " + id);
        System.out.println("Nome: " + nome);
        System.out.println("Categoria: " + categoria);
        System.out.println("Endereço: " + endereco);
        System.out.println("Data: " + dataHora.format(fmt));
        System.out.println("Descrição: " + descricao);
        System.out.println("---------------------------");
    }

    public boolean estaOcorrendoAgora() {
        LocalDateTime agora = LocalDateTime.now();
        return agora.isAfter(dataHora.minusHours(1)) && agora.isBefore(dataHora.plusHours(2));
    }

    public boolean jaOcorreu() {
        return LocalDateTime.now().isAfter(dataHora);
    }
}
