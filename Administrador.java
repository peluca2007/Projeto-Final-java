// Pedro Lucas Sales Larini RA:2767147
public class Administrador extends Pessoa {
    private String cargo;
    private int nivelAcesso;

    public Administrador() {} // Construtor default

    public String getCargo() { return cargo; }
    public void setCargo(String cargo) { this.cargo = cargo; }
    public int getNivelAcesso() { return nivelAcesso; }
    public void setNivelAcesso(int nivelAcesso) { this.nivelAcesso = nivelAcesso; }

    //Sobrescrita
    @Override
    public void exibirDetalhes() {
        System.out.println("- Nome: " + getNome() + " | Cargo: " + getCargo() + 
                           " | Nível de Acesso: " + getNivelAcesso());
    }
}