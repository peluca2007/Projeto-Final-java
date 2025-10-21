// Pessoa.java
// seus nomes: Pedro Lucas Sales Larini RA:2767147
public abstract class Pessoa {
    private String cpf;
    private String nome;
    private String senha;
    private int idade;

    public Pessoa() {
        this.cpf = "";
        this.nome = "";
        this.senha = "";
        this.idade = 0;
    }

    public Pessoa(String cpf, String nome, String senha, int idade) {
        this.cpf = cpf != null ? cpf : "";
        this.nome = nome != null ? nome : "";
        this.senha = senha != null ? senha : "";
        this.idade = Math.max(0, idade);
    }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }
    public int getIdade() { return idade; }
    public void setIdade(int idade) { this.idade = Math.max(0, idade); }

    public boolean autenticar(String senha) {
        if (senha == null) return false;
        return this.senha.equals(senha);
    }

    public abstract void exibirDetalhes();
}
