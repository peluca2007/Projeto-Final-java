// Pedro Lucas Sales Larini RA:2767147
public abstract class Pessoa {
    private String cpf;
    private String nome;
    private String senha;
    private int idade;

    public Pessoa() {} // Construtor default

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }
    public int getIdade() { return idade; }
    public void setIdade(int idade) { this.idade = idade; }

    public boolean autenticar(String senha) {
        return this.senha.equals(senha);
    }
    
    public abstract void exibirDetalhes();
}