// Pedro Lucas Sales Larini RA:2767147
public class Jogador extends Pessoa {
    private String preferencias;
    private String personagemPrincipal;

    public Jogador() {} // Construtor default

    public String getPreferencias() { return preferencias; }
    public void setPreferencias(String preferencias) { this.preferencias = preferencias; }
    public String getPersonagemPrincipal() { return personagemPrincipal; }
    public void setPersonagemPrincipal(String personagemPrincipal) { this.personagemPrincipal = personagemPrincipal; }
    
    //Sobrescrita
    @Override
    public void exibirDetalhes() {
        System.out.println("- Nome: " + getNome() + " | Idade: " + getIdade() + 
                           " | Preferências: " + getPreferencias() + 
                           " | Personagem: " + getPersonagemPrincipal());
    }
}