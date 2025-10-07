// Pedro Lucas Sales Larini RA:2767147


public class PainelDesenvolvedor {
    private TstRpg sistema;

    public PainelDesenvolvedor(TstRpg sistema) {
        this.sistema = sistema;
    }

    public void exibirMenuDesenvolvedor() {
        String opcao;
        do {
            System.out.println("\n--- PAINEL DO ADMINISTRADOR ---");
            System.out.println("1. Listar Pessoas (Relatório)");
            System.out.println("2. Listar Mesas (Relatório)");
            System.out.println("3. Editar Pessoa");
            System.out.println("4. Excluir Pessoa");
            System.out.println("5. Editar Mesa");
            System.out.println("6. Excluir Mesa");
            System.out.println("7. Criar Novo Administrador");
            System.out.println("8. Voltar (Logout)");
            opcao = Leitura.entDados("Escolha uma opção: ");

            switch (opcao) {
                case "1": listarTodasPessoas(); break;
                case "2": listarTodasMesas(); break;
                case "3": editarPessoa(); break;
                case "4": excluirPessoa(); break;
                case "5": editarMesa(); break;
                case "6": excluirMesa(); break;
                case "7": criarAdministrador(); break;
                case "8": System.out.println("Saindo do Painel do Administrador."); break;
                default: System.out.println("Opção inválida.");
            }
        } while (!opcao.equals("8"));
    }

    private void criarAdministrador() {
        System.out.println("\n--- CRIAÇÃO DE NOVO ADMINISTRADOR ---");
        try {
            String cpf = Leitura.entDados("CPF do novo admin: ");
            if (sistema.buscarPessoaPorCpf(cpf) != null) {
                throw new CpfException("ERRO: CPF já cadastrado no sistema.");
            }
            
            Administrador a = new Administrador();
            a.setCpf(cpf);
            a.setNome(Leitura.entDados("Nome: "));
            a.setSenha(Leitura.entDados("Senha: "));
            a.setIdade(Integer.parseInt(Leitura.entDados("Idade: ")));
            a.setCargo(Leitura.entDados("Cargo: "));
            a.setNivelAcesso(Integer.parseInt(Leitura.entDados("Nível de acesso (numérico): ")));
            
            sistema.getPessoas().add(a);
            System.out.println("Administrador cadastrado com sucesso!");

        } catch (CpfException e) {
            System.out.println(e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Erro: Entrada inválida para um campo numérico.");
        }
    }

    private void listarTodasPessoas() {
        System.out.println("\n--- LISTA DE TODAS AS PESSOAS (DETALHADO) ---");
        if (sistema.getPessoas().isEmpty()) {
            System.out.println("Nenhuma pessoa cadastrada.");
            return;
        }
        for (Pessoa p : sistema.getPessoas()) {
            // Exibe os detalhes públicos primeiro
            p.exibirDetalhes(); 
            
            // Exibe os dados administrativos/privados
            System.out.println("  [Admin Info] CPF: " + p.getCpf() + " | Senha: " + p.getSenha()); //Reflexividade
            System.out.println("--------------------------------------------------");
        }
    }

    private void listarTodasMesas() {
        System.out.println("\n--- LISTA DE TODAS AS MESAS ---");
        sistema.getMesas().forEach(m -> System.out.println(m.toString()));
    }

    private void editarPessoa() {
        String cpf = Leitura.entDados("Digite o CPF da pessoa a ser editada: ");
        Pessoa p = sistema.buscarPessoaPorCpf(cpf);
        if (p == null) {
            System.out.println("Pessoa não encontrada.");
            return;
        }
        System.out.println("Editando: " + p.getNome());
        p.setNome(Leitura.entDados("Novo nome: "));
        p.setSenha(Leitura.entDados("Nova senha: "));
        System.out.println("Pessoa atualizada com sucesso!");
    }

    private void excluirPessoa() {
        String cpf = Leitura.entDados("Digite o CPF da pessoa a ser excluída: ");
        Pessoa p = sistema.buscarPessoaPorCpf(cpf);
        if (p == null) {
            System.out.println("Pessoa não encontrada.");
            return;
        }
        String confirmacao = Leitura.entDados("Tem certeza que deseja excluir " + p.getNome() + "? (S/N)");
        if (confirmacao.equalsIgnoreCase("S")) {
            // Remove o mestre de qualquer mesa que ele seja dono
            if (p instanceof Mestre) {
                sistema.getMesas().stream()
                    .filter(mesa -> mesa.getDono() != null && mesa.getDono().equals(p))
                    .forEach(mesa -> mesa.setDono(null)); // Define o dono como nulo
            }
            // Remove o jogador de todas as mesas em que participa
            if (p instanceof Jogador) {
                sistema.getMesas().forEach(mesa -> mesa.removerParticipante((Jogador) p));
            }
            sistema.getPessoas().remove(p);
            System.out.println("Pessoa excluída com sucesso.");
        }
    }

    private void editarMesa() {
        try {
            int id = Integer.parseInt(Leitura.entDados("Digite o ID da mesa a ser editada: "));
            Mesa m = sistema.buscarMesaPorId(id);
            if (m == null) {
                System.out.println("Mesa não encontrada.");
                return;
            }
            System.out.println("Editando: " + m.getNome());
            m.setNome(Leitura.entDados("Novo nome da mesa: "));
            m.setSistema(Leitura.entDados("Novo sistema de RPG: "));
            m.setMaxJogadores(Integer.parseInt(Leitura.entDados("Novo máximo de jogadores: ")));
            m.setIdadeMinima(Integer.parseInt(Leitura.entDados("Nova idade mínima: ")));
            System.out.println("Mesa atualizada com sucesso!");
        } catch (NumberFormatException e) {
            System.out.println("ID, idade ou número de jogadores inválido.");
        }
    }

    private void excluirMesa() {
        try {
            int id = Integer.parseInt(Leitura.entDados("Digite o ID da mesa a ser excluída: "));
            Mesa m = sistema.buscarMesaPorId(id);
            if (m == null) {
                System.out.println("Mesa não encontrada.");
                return;
            }
            String confirmacao = Leitura.entDados("Tem certeza que deseja excluir a mesa " + m.getNome() + "? (S/N)");
            if (confirmacao.equalsIgnoreCase("S")) {
                sistema.getMesas().remove(m);
                System.out.println("Mesa excluída com sucesso.");
            }
        } catch (NumberFormatException e) {
            System.out.println("ID inválido.");
        }
    }
}