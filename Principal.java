//Pedro Lucas Sales Larini RA:2767147
import java.util.ArrayList;
import java.util.List;
import java.time.DayOfWeek; // MUDANÇA: Importar DayOfWeek

public class Principal implements IRelatorio {
    private List<Pessoa> pessoas;
    private List<Mesa> mesas;

    // Construtor implementado
    public Principal() {
        this.pessoas = new ArrayList<>();
        this.mesas = new ArrayList<>();
        carregarDadosIniciais();
    }

    public static void main(String[] args) {
        Principal sistema = new Principal();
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
                case "1": moduloLogin();
                    break;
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
                // 'this' é a instância atual da classe Principal
                new PainelMestre((Mestre) usuario, this).exibirMenuMestre();
            } else if (usuario instanceof Jogador) {
                painelJogador((Jogador) usuario);
            } else if (usuario instanceof Administrador) {
                // 'this' é a instância atual da classe Principal
                new PainelDesenvolvedor(this).exibirMenuDesenvolvedor();
            }
        } else {
            System.out.println("CPF ou senha incorretos.");
        }
    }

    public void moduloCadastro() {
        try { cadastrarPessoa();
        }
        catch (CpfException e) { System.out.println(e.getMessage());
        }
        catch (NumberFormatException e) { System.out.println("Entrada inválida para um campo numérico. Tente novamente.");
        }
        catch (IllegalArgumentException e) { System.out.println("Erro no cadastro: " + e.getMessage());
        }
    }

    private void cadastrarPessoa() throws CpfException, NumberFormatException {
        System.out.println("\n--- CADASTRO DE NOVO USUÁRIO ---");
        String tipo = Leitura.entDados("Deseja cadastrar um (1) Mestre ou (2) Jogador? ");
        String cpf = Leitura.entDados("CPF: ");
        if (buscarPessoaPorCpf(cpf) != null) throw new CpfException("ERRO: CPF já cadastrado no sistema.");
        String nome = Leitura.entDados("Nome: ");
        String senha = Leitura.entDados("Senha: ");
        int idade = Integer.parseInt(Leitura.entDados("Idade: "));
        String email = Leitura.entDados("Email (para contato): ");
        switch (tipo) {
            case "1":
                String experiencia = Leitura.entDados("Nível de experiência: ");
                String sistemasPreferidos = Leitura.entDados("Sistemas de RPG preferidos: ");
                Mestre m = new Mestre(cpf, nome, senha, idade, email, experiencia, sistemasPreferidos);
                pessoas.add(m);
                System.out.println("Mestre cadastrado com sucesso!");
                break;
            case "2":
                String preferencias = Leitura.entDados("Preferências de jogo: ");
                String biografia = Leitura.entDados("Mini-Biografia (sua 'propaganda'): ");
                Jogador j = new Jogador(cpf, nome, senha, idade, email, preferencias, biografia);
                pessoas.add(j);
                System.out.println("Jogador cadastrado com sucesso!");
                break;
            default:
                System.out.println("Opção de cadastro inválida.");
        }
    }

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
                    } catch (NumberFormatException e) { System.out.println("ID inválido.");
                    }
                    break;
                case "3": System.out.println("Saindo do painel do jogador."); break;
                default: System.out.println("Opção inválida.");
            }
        } while (!opcao.equals("3"));
    }

    //Sobrescrita
    @Override
    public void gerarRelatorio() {
        System.out.println("\n--- RELATÓRIO GERAL DO SISTEMA ---");
        System.out.println("\n== PESSOAS CADASTRADAS (" + pessoas.size() + ") ==");
        if (pessoas.isEmpty()) System.out.println("Nenhuma pessoa cadastrada."); else pessoas.forEach(Pessoa::exibirDetalhes);
        System.out.println("\n== MESAS CRIADAS (" + mesas.size() + ") ==");
        if (mesas.isEmpty()) System.out.println("Nenhuma mesa criada."); else mesas.forEach(m -> System.out.println(m.toString()));
    }

    public Pessoa buscarPessoaPorCpf(String cpf) {
        return pessoas.stream().filter(p -> p.getCpf().equals(cpf)).findFirst().orElse(null);
    }

    public Mesa buscarMesaPorId(int id) {
        return mesas.stream().filter(m -> m.getId() == id).findFirst().orElse(null);
    }

    public List<Mesa> getMesas() { return mesas; }
    public List<Pessoa> getPessoas() { return pessoas; }

    // MUDANÇA: 'diaSemana' agora é DayOfWeek, não String
    public boolean isHorarioDisponivel(Sala sala, DayOfWeek diaSemana, int startHour, int endHour) {
        for (Mesa mesaExistente : this.mesas) {
            if (mesaExistente.getSala() == null || mesaExistente.getDiaSemana() == null) continue;
            
            boolean salaConflito = mesaExistente.getSala().getId() == sala.getId();
            
            // MUDANÇA: Compara objetos DayOfWeek (muito melhor!)
            // O erro era usar '.equalsIgnoreCase' em um objeto DayOfWeek
            boolean diaConflito = mesaExistente.getDiaSemana().equals(diaSemana); 
            
            boolean horariosSeSobrepoem = !(endHour <= mesaExistente.getStartHour() || startHour >= mesaExistente.getEndHour());
            
            if (salaConflito && diaConflito && horariosSeSobrepoem) return false;
        }
        return true;
    }

    private void carregarDadosIniciais() {
        Sala.criarSala("Sala 01");
        Sala.criarSala("Sala 02");
        Sala.criarSala("Sala 03");

        Mestre mestreGandalf = new Mestre("101", "Gandalf, o Cinzento", "anel", 600, "gandalf@meio.com",
                                          "Mago Istari", "O Um Anel, D&D");
        pessoas.add(mestreGandalf);

        Mestre mestreDumbledore = new Mestre("202", "Albus Dumbledore", "trouxas", 115, "diretor@hogwarts.com",
                                            "Diretor de Hogwarts", "Harry Potter RPG");
        pessoas.add(mestreDumbledore);

        Jogador jogadorFrodo = new Jogador("111", "Frodo Bolseiro", "condado", 33, "frodo@bolsa.com",
                                         "Aventura e furtividade", "Portador do anel, pequeno e corajoso.");
        pessoas.add(jogadorFrodo);

        Jogador jogadorHarry = new Jogador("333", "Harry Potter", "hogwarts", 17, "harry@potter.com",
                                        "Magia e mistério", "O menino que sobreviveu, busca mesas de mistério.");
        pessoas.add(jogadorHarry);

        Administrador admin = new Administrador("999", "Sistema Admin", "admin123", 99, "admin@rpgplace.com",
                                               "Gerente do Sistema", 5);
        pessoas.add(admin);

        Sala s1 = Sala.getTodasSalas().get(0); // Sala 01
        Sala s3 = Sala.getTodasSalas().get(2); // Sala 03

        // MUDANÇA: Usar DayOfWeek.SATURDAY em vez de "Sábado"
        Mesa mesaSociedade = new Mesa(1, "A Sociedade do Anel", "O Um Anel", mestreGandalf, 8, 16,
                                     s1, 14, 18, DayOfWeek.SATURDAY, "Jogadores");
        try { 
            // MUDANÇA: Passar o dia para o método reservar()
            s1.reservar(DayOfWeek.SATURDAY, 14, 18); 
        } catch (DominioException e) { /* ignora */ }
        
        try { mesaSociedade.adicionarParticipante(jogadorFrodo);
        } catch (DominioException e) { System.out.println(e.getMessage()); }
        mesas.add(mesaSociedade);
        
        // MUDANÇA: Usar DayOfWeek.FRIDAY em vez de "Sexta"
        Mesa mesaHogwarts = new Mesa(2, "As Aventuras em Hogwarts", "Harry Potter RPG", mestreDumbledore, 6, 12,
                                    s3, 19, 22, DayOfWeek.FRIDAY, "Mestre");
        try { 
            // MUDANÇA: Passar o dia para o método reservar()
            s3.reservar(DayOfWeek.FRIDAY, 19, 22); 
        } catch (DominioException e) { /* ignora */ }
        
        try { mesaHogwarts.adicionarParticipante(jogadorHarry);
        } catch (DominioException e) { System.out.println(e.getMessage()); }
        mesas.add(mesaHogwarts);
    }
}