// Mestre.java
// seus nomes: Pedro Lucas Sales Larini RA:2767147
public class Mestre extends Pessoa {
    private String experiencia;
    private String sistemasPreferidos;
    private String email;

    public Mestre() {
        super();
        this.experiencia = "";
        this.sistemasPreferidos = "";
        this.email = "";
    }

    public Mestre(String cpf, String nome, String senha, int idade, String email, String experiencia, String sistemasPreferidos) {
        super(cpf, nome, senha, idade);
        this.email = email != null ? email : "";
        this.experiencia = experiencia != null ? experiencia : "";
        this.sistemasPreferidos = sistemasPreferidos != null ? sistemasPreferidos : "";
    }

    public String getExperiencia() { return experiencia; }
    public void setExperiencia(String experiencia) { this.experiencia = experiencia; }
    public String getSistemasPreferidos() { return sistemasPreferidos; }
    public void setSistemasPreferidos(String sistemasPreferidos) { this.sistemasPreferidos = sistemasPreferidos; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    @Override
    public void exibirDetalhes() {
        System.out.println("- Nome: " + getNome()
                + " | Idade: " + getIdade()
                + " | E-mail: " + (getEmail() != null && !getEmail().isEmpty() ? getEmail() : "N/A")
                + " | Experiência: " + (getExperiencia() != null && !getExperiencia().isEmpty() ? getExperiencia() : "N/A")
                + " | Sistemas: " + (getSistemasPreferidos() != null && !getSistemasPreferidos().isEmpty() ? getSistemasPreferidos() : "N/A"));
    }
}


