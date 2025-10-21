// Jogador.java
// seus nomes: Pedro Lucas Sales Larini RA:2767147
public class Jogador extends Pessoa {
    private String preferencias;
    private String biografia;
    private String email;

    public Jogador() {
        super();
        this.preferencias = "";
        this.biografia = "";
        this.email = "";
    }

    public Jogador(String cpf, String nome, String senha, int idade, String email, String preferencias, String biografia) {
        super(cpf, nome, senha, idade);
        this.email = email != null ? email : "";
        this.preferencias = preferencias != null ? preferencias : "";
        this.biografia = biografia != null ? biografia : "";
    }

    public String getPreferencias() { return preferencias; }
    public void setPreferencias(String preferencias) { this.preferencias = preferencias; }
    public String getBiografia() { return biografia; }
    public void setBiografia(String biografia) { this.biografia = biografia; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    @Override
    public void exibirDetalhes() {
        System.out.println("- Nome: " + getNome()
                + " | Idade: " + getIdade()
                + " | Preferências: " + (getPreferencias() != null && !getPreferencias().isEmpty() ? getPreferencias() : "N/A")
                + " | Biografia: " + (getBiografia() != null && !getBiografia().isEmpty() ? getBiografia() : "N/A"));
    }
}
