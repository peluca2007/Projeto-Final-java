
// Pedro Lucas Sales Larini RA:2767147

public class Mestre extends Pessoa {
    private String experiencia;
    private String sistemasPreferidos;

    public Mestre() {} // Construtor default

    public String getExperiencia() { return experiencia; }
    public void setExperiencia(String experiencia) { this.experiencia = experiencia; }
    public String getSistemasPreferidos() { return sistemasPreferidos; }
    public void setSistemasPreferidos(String sistemasPreferidos) { this.sistemasPreferidos = sistemasPreferidos; }

    //Sobrescrita
    @Override
    public void exibirDetalhes() {
        System.out.println("- Nome: " + getNome() + " | Idade: " + getIdade() +
                           " | Experiência: " + getExperiencia() +
                           " | Sistemas Preferidos: " + getSistemasPreferidos());
    }
}