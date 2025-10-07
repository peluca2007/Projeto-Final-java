// Pedro Lucas Sales Larini RA:2767147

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

    public Mesa() { // Construtor default
        this.participantes = new ArrayList<>();
        this.maxJogadores = 5; // valor padrão
        this.idadeMinima = 0; // valor padrão
    }
    
    public Mesa(int id, String nome, String sistema, Mestre dono) {
        this.id = id;
        this.nome = nome;
        this.sistema = sistema;
        this.dono = dono;
        this.participantes = new ArrayList<>();
        this.maxJogadores = 5; // valor padrão
        this.idadeMinima = 0;  // valor padrão
    }

    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getSistema() { return sistema; }
    public void setSistema(String sistema) { this.sistema = sistema; }
    public Mestre getDono() { return dono; }
    public void setDono(Mestre dono) { this.dono = dono; }
    public List<Jogador> getParticipantes() { return participantes; }
    public int getMaxJogadores() { return maxJogadores; }
    public void setMaxJogadores(int maxJogadores) { this.maxJogadores = maxJogadores; }
    public int getIdadeMinima() { return idadeMinima; }
    public void setIdadeMinima(int idadeMinima) { this.idadeMinima = idadeMinima; }

    // Método que lança exceções customizadas
    public void adicionarParticipante(Jogador jogador) throws DominioException {
        if (participantes.size() >= maxJogadores) {
            throw new DominioException("ERRO: Mesa já atingiu o número máximo de jogadores.");
        }
        if (jogador.getIdade() < idadeMinima) {
            throw new DominioException("ERRO: Jogador não atende ao requisito de idade mínima da mesa.");
        }
        if (this.participantes.contains(jogador)) {
            throw new DominioException("ERRO: Jogador já está na mesa.");
        }
        this.participantes.add(jogador);
    }

    public void removerParticipante(Jogador jogador) {
        this.participantes.remove(jogador);
    }
    
    // Exibe para jogadores: nomes e quantidade
    public void exibirParticipantesParaJogador() {
        System.out.println("Jogadores na mesa (" + participantes.size() + "/" + maxJogadores + "):");
        for (Jogador j : participantes) {
            System.out.println("- " + j.getNome());
        }
    }

    // Exibe para mestre: nome, idade e preferências
    public void exibirParticipantesParaMestre() {
        System.out.println("Jogadores na mesa (" + participantes.size() + "/" + maxJogadores + "):");
        for (Jogador j : participantes) {
            System.out.println("- Nome: " + j.getNome() + " | Idade: " + j.getIdade() + " | Preferências: " + j.getPreferencias());
        }
    }

    //Sobrescrita
    @Override
    public String toString() {
        String nomeMestre = (this.getDono() != null) ? this.getDono().getNome() : "N/D"; //Reflexividade
        return "Mesa ID=" + id + " | Nome=" + nome + " | Sistema=" + sistema + " | Mestre=" + nomeMestre +
               " | Jogadores: " + participantes.size() + "/" + maxJogadores + " | Idade mínima: " + idadeMinima;
    }
}