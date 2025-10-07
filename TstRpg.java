// Pedro Lucas Sales Larini RA:2767147

import java.util.ArrayList;
import java.util.List;

public class TstRpg implements IRelatorio {
    private List<Pessoa> pessoas;
    private List<Mesa> mesas;

    public TstRpg() {
        this.pessoas = new ArrayList<>();
        this.mesas = new ArrayList<>();
        carregarDadosIniciais();
    }

    public static void main(String[] args) {
        TstRpg sistema = new TstRpg();
        sistema.executar();
    }

    public void executar() {
        String opcao;
        do {
            System.out.println("\n===== SISTEMA DE MESAS DE RPG =====");
            System.out.println("1. Login");
            System.out.println("2. Cadastrar Novo Usuário");
            System.out.println("3. Sair"); 
            opcao = Leitura.entDados("Escolha uma opção: ");

            switch (opcao) {
                case "1": moduloLogin(); break;
                case "2": moduloCadastro(); break;
                case "3": System.out.println("Obrigado por usar o sistema!"); break;
                default: System.out.println("Opção inválida.");
            }
        } while (!opcao.equals("3"));
    }
    
    public void moduloLogin() {
        System.out.println("\n--- LOGIN ---");
        String cpf = Leitura.entDados("CPF: ");
        String senha = Leitura.entDados("Senha: ");

        Pessoa usuario = buscarPessoaPorCpf(cpf);
        if (usuario != null && usuario.autenticar(senha)) {
            System.out.println("Login bem-sucedido! Bem-vindo(a), " + usuario.getNome());
            if (usuario instanceof Mestre) {
                new PainelMestre((Mestre) usuario, this).exibirMenuMestre();
            } else if (usuario instanceof Jogador) {
                painelJogador((Jogador) usuario);
            } else if (usuario instanceof Administrador) {
                // Login de admin agora abre o painel de desenvolvedor/admin
                new PainelDesenvolvedor(this).exibirMenuDesenvolvedor();
            }
        } else {
            System.out.println("CPF ou senha incorretos.");
        }
    }

    public void moduloCadastro() {
        try {
            cadastrarPessoa();
        } catch (CpfException e) {
            System.out.println(e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Entrada inválida para um campo numérico. Tente novamente.");
        }
    }

    private void cadastrarPessoa() throws CpfException {
        System.out.println("\n--- CADASTRO DE NOVO USUÁRIO ---");
        // A pergunta agora só oferece Mestre ou Jogador
        String tipo = Leitura.entDados("Deseja cadastrar um (1) Mestre ou (2) Jogador? ");
        
        String cpf = Leitura.entDados("CPF: ");
        if (buscarPessoaPorCpf(cpf) != null) {
            throw new CpfException("ERRO: CPF já cadastrado no sistema.");
        }
        
        String nome = Leitura.entDados("Nome: ");
        String senha = Leitura.entDados("Senha: ");
        int idade = Integer.parseInt(Leitura.entDados("Idade: "));

        switch (tipo) {
            case "1":
                Mestre m = new Mestre();
                m.setCpf(cpf); m.setNome(nome); m.setSenha(senha); m.setIdade(idade);
                m.setExperiencia(Leitura.entDados("Nível de experiência: "));
                m.setSistemasPreferidos(Leitura.entDados("Sistemas de RPG preferidos: "));
                pessoas.add(m);
                System.out.println("Mestre cadastrado com sucesso!");
                break;
            case "2":
                Jogador j = new Jogador();
                j.setCpf(cpf); j.setNome(nome); j.setSenha(senha); j.setIdade(idade);
                j.setPreferencias(Leitura.entDados("Preferências de jogo: "));
                j.setPersonagemPrincipal(Leitura.entDados("Nome do personagem principal: "));
                pessoas.add(j);
                System.out.println("Jogador cadastrado com sucesso!");
                break;
            // O caso 3 (Administrador) foi removido daqui.
            default:
                System.out.println("Opção de cadastro inválida.");
        }
    }
    
    // Painel do Jogador: pode ver todas as mesas
    public void painelJogador(Jogador jogadorLogado) {
        String opcao;
        do {
            System.out.println("\n--- PAINEL DO JOGADOR: " + jogadorLogado.getNome() + " ---");
            System.out.println("1. Ver todas as mesas");
            System.out.println("2. Ver jogadores de uma mesa");
            System.out.println("3. Sair");
            opcao = Leitura.entDados("Escolha uma opção: ");

            switch (opcao) {
                case "1":
                    System.out.println("\n--- TODAS AS MESAS DO SISTEMA ---");
                    if (mesas.isEmpty()) System.out.println("Nenhuma mesa disponível.");
                    else mesas.forEach(m -> System.out.println(m.toString()));
                    break;
                case "2":
                    try {
                        int idMesa = Integer.parseInt(Leitura.entDados("Digite o ID da mesa: "));
                        Mesa mesa = buscarMesaPorId(idMesa);
                        if (mesa != null) mesa.exibirParticipantesParaJogador();
                        else System.out.println("Mesa não encontrada.");
                    } catch (NumberFormatException e) {
                        System.out.println("ID inválido.");
                    }
                    break;
                case "3": System.out.println("Saindo do painel do jogador."); break;
                default: System.out.println("Opção inválida.");
            }
        } while (!opcao.equals("3"));
    }

    //Só Administrador pode consultar relatórios
    public void moduloRelatorio() {
        String cpf = Leitura.entDados("CPF do administrador: ");
        String senha = Leitura.entDados("Senha: ");
        Pessoa usuario = buscarPessoaPorCpf(cpf);
        if (usuario instanceof Administrador && usuario.autenticar(senha)) {
            gerarRelatorio();
        } else {
            System.out.println("Acesso negado! Apenas administradores podem consultar relatórios.");
        }
    }

    //Sobrescrita (do método da Interface IRelatorio)
    @Override
    public void gerarRelatorio() {
        System.out.println("\n--- RELATÓRIO GERAL DO SISTEMA ---");
        System.out.println("\n== PESSOAS CADASTRADAS (" + pessoas.size() + ") ==");
        if (pessoas.isEmpty()) System.out.println("Nenhuma pessoa cadastrada.");
        else pessoas.forEach(Pessoa::exibirDetalhes);
        
        System.out.println("\n== MESAS CRIADAS (" + mesas.size() + ") ==");
        if (mesas.isEmpty()) System.out.println("Nenhuma mesa criada.");
        else mesas.forEach(m -> System.out.println(m.toString()));
    }

    public Pessoa buscarPessoaPorCpf(String cpf) {
        return pessoas.stream().filter(p -> p.getCpf().equals(cpf)).findFirst().orElse(null);
    }
    
    public Mesa buscarMesaPorId(int id) {
        return mesas.stream().filter(m -> m.getId() == id).findFirst().orElse(null);
    }

    public List<Pessoa> getPessoas() { return pessoas; }
    public List<Mesa> getMesas() { return mesas; }

    private void carregarDadosIniciais() {
        // Mestres
        Mestre mestreGandalf = new Mestre();
        mestreGandalf.setCpf("101");
        mestreGandalf.setNome("Gandalf, o Cinzento");
        mestreGandalf.setSenha("anel");
        mestreGandalf.setIdade(600);
        mestreGandalf.setExperiencia("Mago Istari");
        mestreGandalf.setSistemasPreferidos("O Um Anel, D&D");
        pessoas.add(mestreGandalf);

        Mestre mestreDumbledore = new Mestre();
        mestreDumbledore.setCpf("202");
        mestreDumbledore.setNome("Albus Dumbledore");
        mestreDumbledore.setSenha("trouxas");
        mestreDumbledore.setIdade(115);
        mestreDumbledore.setExperiencia("Diretor de Hogwarts");
        mestreDumbledore.setSistemasPreferidos("Harry Potter RPG");
        pessoas.add(mestreDumbledore);
        
        // Jogadores
        Jogador jogadorFrodo = new Jogador();
        jogadorFrodo.setCpf("111");
        jogadorFrodo.setNome("Frodo Bolseiro");
        jogadorFrodo.setSenha("condado");
        jogadorFrodo.setIdade(33);
        jogadorFrodo.setPreferencias("Aventura e furtividade");
        jogadorFrodo.setPersonagemPrincipal("Pippin");
        pessoas.add(jogadorFrodo);
        
        Jogador jogadorHarry = new Jogador();
        jogadorHarry.setCpf("333");
        jogadorHarry.setNome("Harry Potter");
        jogadorHarry.setSenha("hogwarts");
        jogadorHarry.setIdade(17);
        jogadorHarry.setPreferencias("Magia e mistério");
        jogadorHarry.setPersonagemPrincipal("Ciclope");
        pessoas.add(jogadorHarry);
        
        // Administrador
        Administrador admin = new Administrador();
        admin.setCpf("999");
        admin.setNome("Sistema Admin");
        admin.setSenha("admin123");
        admin.setIdade(99);
        admin.setCargo("Gerente do Sistema");
        admin.setNivelAcesso(5);
        pessoas.add(admin);

        // Mesas
        Mesa mesaSociedade = new Mesa();
        mesaSociedade.setId(1);
        mesaSociedade.setNome("A Sociedade do Anel");
        mesaSociedade.setSistema("O Um Anel");
        mesaSociedade.setDono(mestreGandalf); //Reflexividade
        mesaSociedade.setIdadeMinima(16);
        mesaSociedade.setMaxJogadores(8);
        try {
            mesaSociedade.adicionarParticipante(jogadorFrodo);
        } catch (DominioException e) {
            System.out.println("Erro ao carregar dados iniciais (Mesa Sociedade): " + e.getMessage());
        }
        mesas.add(mesaSociedade);

        Mesa mesaHogwarts = new Mesa();
        mesaHogwarts.setId(2);
        mesaHogwarts.setNome("As Aventuras em Hogwarts");
        mesaHogwarts.setSistema("Harry Potter RPG");
        mesaHogwarts.setDono(mestreDumbledore); //Reflexividade
        mesaHogwarts.setIdadeMinima(12);
        mesaHogwarts.setMaxJogadores(6);
        try {
            mesaHogwarts.adicionarParticipante(jogadorHarry);
        } catch (DominioException e) {
            System.out.println("Erro ao carregar dados iniciais (Mesa Hogwarts): " + e.getMessage());
        }
        mesas.add(mesaHogwarts);
    }
}