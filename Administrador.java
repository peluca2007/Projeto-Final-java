// Administrador.java
// seus nomes: Pedro Lucas Sales Larini RA:2767147
public class Administrador extends Pessoa {
    private String cargo;
    private int nivelAcesso;
    private String email;

    public Administrador() {
        super();
        this.cargo = "";
        this.nivelAcesso = 0;
        this.email = "";
    }

    public Administrador(String cpf, String nome, String senha, int idade, String email, String cargo, int nivelAcesso) {
        super(cpf, nome, senha, idade);
        this.email = email != null ? email : "";
        this.cargo = cargo != null ? cargo : "";
        this.nivelAcesso = Math.max(0, nivelAcesso);
    }

    public String getCargo() { return cargo; }
    public void setCargo(String cargo) { this.cargo = cargo; }
    public int getNivelAcesso() { return nivelAcesso; }
    public void setNivelAcesso(int nivelAcesso) { this.nivelAcesso = Math.max(0, nivelAcesso); }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    @Override
    public void exibirDetalhes() {
        System.out.println("- Nome: " + getNome() + " | Cargo: " + getCargo() +
                           " | Nível de Acesso: " + getNivelAcesso());
    }
}

