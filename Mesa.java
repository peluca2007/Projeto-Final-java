// Arquivo: Mesa.java
// seus nomes: Pedro Lucas Sales Larini RA:2767147

import java.time.DayOfWeek;
import java.util.ArrayList;
import java.util.List;

public class Mesa {
    private int id;
    private String nome;
    private String sistema;
    private Mestre dono;
    private List<Jogador> participantes;
    private int maxJogadores;
    private int idadeMinima;
    private Sala sala;
    private int startHour;
    private int endHour;
    private DayOfWeek diaSemana;
    private String modeloPagamento;

    // Construtor
    public Mesa(int id, String nome, String sistema, Mestre dono, int maxJogadores, int idadeMinima,
                Sala sala, int startHour, int endHour, DayOfWeek diaSemana, String modeloPagamento) {
        this.id = id;
        this.nome = nome != null ? nome : "";
        this.sistema = sistema != null ? sistema : "";
        this.dono = dono;
        this.participantes = new ArrayList<>();
        this.maxJogadores = Math.max(1, maxJogadores);
        this.idadeMinima = Math.max(0, idadeMinima);
        this.sala = sala;
        this.startHour = startHour;
        this.endHour = endHour;
        this.diaSemana = diaSemana;
        this.modeloPagamento = modeloPagamento != null ? modeloPagamento : "";
    }

    // getters e setters básicos
    public int getId() { return id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getSistema() { return sistema; }
    public void setSistema(String sistema) { this.sistema = sistema; }
    public Mestre getDono() { return dono; }
    public void setDono(Mestre dono) { this.dono = dono; }
    public List<Jogador> getParticipantes() { return participantes; }
    public int getMaxJogadores() { return maxJogadores; }
    public void setMaxJogadores(int maxJogadores) { this.maxJogadores = Math.max(1, maxJogadores); }
    public int getIdadeMinima() { return idadeMinima; }
    public void setIdadeMinima(int idadeMinima) { this.idadeMinima = Math.max(0, idadeMinima); }
    public Sala getSala() { return sala; }
    public int getStartHour() { return startHour; }
    public int getEndHour() { return endHour; }
    public DayOfWeek getDiaSemana() { return diaSemana; }
    public String getModeloPagamento() { return modeloPagamento; }

    public void adicionarParticipante(Jogador jogador) throws DominioException {
        if (participantes.size() >= maxJogadores) throw new DominioException("ERRO: Mesa já atingiu o número máximo de jogadores.");
        if (jogador.getIdade() < idadeMinima) throw new DominioException("ERRO: Jogador não atende ao requisito de idade mínima da mesa.");
        if (this.participantes.contains(jogador)) throw new DominioException("ERRO: Jogador já está na mesa.");
        this.participantes.add(jogador);
    }

    public void removerParticipante(Jogador jogador) { this.participantes.remove(jogador); }

    public void exibirParticipantesParaJogador() {
        System.out.println("Jogadores na mesa (" + participantes.size() + "/" + maxJogadores + "): ");
        for (Jogador j : participantes) System.out.println("- " + j.getNome());
    }

    public void exibirParticipantesParaMestre() {
        System.out.println("Jogadores na mesa (" + participantes.size() + "/" + maxJogadores + "): ");
        for (Jogador j : participantes) System.out.println("- Nome: " + j.getNome() + " | Idade: " + j.getIdade() + " | Preferências: " + j.getPreferencias());
    }

    @Override
    public String toString() {
        String nomeMestre = (this.getDono() != null) ? this.getDono().getNome() : "N/D"; //Reflexividade
        String salaDesc = (sala != null) ? sala.getNome() : "(Sala não definida)";
        String horarioDesc = formatHora(startHour) + "-" + formatHora(endHour);
        String dia = diaSemana != null ? diaSemana.toString() : "N/D";
        return "Mesa ID=" + id + " | Nome=" + nome + " | Sistema=" + sistema + " | Mestre=" + nomeMestre +
                " | Local: " + salaDesc + " (" + dia + ", " + horarioDesc + ")" +
                " | Pagamento: " + modeloPagamento + " | Jogadores: " + participantes.size() + "/" + maxJogadores +
                " | Idade mínima: " + idadeMinima;
    }

    private String formatHora(int h) { int hh = h; if (hh >= 24) hh -= 24; return String.format("%02d:00", hh); }
}
