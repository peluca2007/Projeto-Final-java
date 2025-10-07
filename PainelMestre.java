// Pedro Lucas Sales Larini RA:2767147

import java.util.List;
import java.util.stream.Collectors;

public class PainelMestre {
    private Mestre mestreLogado;
    private TstRpg sistema;

    public PainelMestre(Mestre mestreLogado, TstRpg sistema) {
        this.mestreLogado = mestreLogado;
        this.sistema = sistema;
    }

    public void exibirMenuMestre() {
        String opcao;
        do {
            System.out.println("\n--- PAINEL DO MESTRE: " + mestreLogado.getNome() + " ---");
            System.out.println("1. Criar Nova Mesa");
            System.out.println("2. Gerenciar Minhas Mesas");
            System.out.println("3. Ver Todas as Mesas do Sistema");
            System.out.println("4. Sair");
            opcao = Leitura.entDados("Escolha uma opção: ");

            switch (opcao) {
                case "1": criarMesa(); break;
                case "2": gerenciarMinhasMesas(); break;
                case "3": verTodasAsMesas(); break;
                case "4": System.out.println("Saindo do painel do mestre."); break;
                default: System.out.println("Opção inválida.");
            }
        } while (!opcao.equals("4"));
    }

    private void criarMesa() {
        System.out.println("\n--- CRIAÇÃO DE NOVA MESA ---");
        try {
            String nomeMesa = Leitura.entDados("Nome da mesa: ");
            String sistemaRpg = Leitura.entDados("Sistema de RPG: ");
            int maxJogadores = Integer.parseInt(Leitura.entDados("Máximo de jogadores: "));
            int idadeMinima = Integer.parseInt(Leitura.entDados("Idade mínima para participar: "));
            
            Mesa novaMesa = new Mesa();
            novaMesa.setId(sistema.getMesas().size() + 1);
            novaMesa.setNome(nomeMesa);
            novaMesa.setSistema(sistemaRpg);
            novaMesa.setDono(this.mestreLogado);
            novaMesa.setMaxJogadores(maxJogadores);
            novaMesa.setIdadeMinima(idadeMinima);
            
            sistema.getMesas().add(novaMesa);
            System.out.println("Mesa '" + nomeMesa + "' criada com sucesso!");
        } catch (NumberFormatException e) {
            System.out.println("Erro: Entrada inválida para um campo numérico. A criação da mesa foi cancelada.");
        }
    }

    private void gerenciarMinhasMesas() {
        List<Mesa> minhasMesas = sistema.getMesas().stream()
                .filter(mesa -> mestreLogado.equals(mesa.getDono()))
                .collect(Collectors.toList());

        if (minhasMesas.isEmpty()) {
            System.out.println("Você ainda não criou nenhuma mesa.");
            return;
        }

        System.out.println("\n--- MINHAS MESAS ---");
        for (int i = 0; i < minhasMesas.size(); i++) {
            System.out.println((i + 1) + ". " + minhasMesas.get(i).toString());
        }

        try {
            int escolha = Integer.parseInt(Leitura.entDados("Escolha uma mesa para gerenciar (ou 0 para voltar): "));
            if (escolha > 0 && escolha <= minhasMesas.size()) {
                menuGerenciamento(minhasMesas.get(escolha - 1));
            }
        } catch (NumberFormatException e) {
            System.out.println("Entrada inválida.");
        }
    }

    private void menuGerenciamento(Mesa mesa) {
        String opcao;
        do {
            System.out.println("\n--- GERENCIANDO MESA: " + mesa.getNome() + " ---");
            System.out.println("1. Adicionar Jogador");
            System.out.println("2. Remover Jogador");
            System.out.println("3. Ver Jogadores da Mesa");
            System.out.println("4. Excluir Mesa");
            System.out.println("5. Voltar");
            opcao = Leitura.entDados("Escolha uma opção: ");

            switch (opcao) {
                case "1": adicionarJogador(mesa); break;
                case "2": removerJogador(mesa); break;
                case "3": mesa.exibirParticipantesParaMestre(); break;
                case "4": if (excluirMesa(mesa)) return; break;
                case "5": break;
                default: System.out.println("Opção inválida.");
            }
        } while (!opcao.equals("5"));
    }

    private void adicionarJogador(Mesa mesa) {
        String cpfJogador = Leitura.entDados("Digite o CPF do jogador a ser adicionado: ");
        Pessoa p = sistema.buscarPessoaPorCpf(cpfJogador);
        if (p instanceof Jogador) {
            try {
                mesa.adicionarParticipante((Jogador) p);
                System.out.println("Jogador " + p.getNome() + " adicionado à mesa!");
            } catch (DominioException e) {
                System.out.println(e.getMessage());
            }
        } else {
            System.out.println("CPF não encontrado ou não pertence a um jogador.");
        }
    }
    
    private void removerJogador(Mesa mesa) {
        String cpfJogador = Leitura.entDados("Digite o CPF do jogador a ser removido: ");
        Jogador jogadorParaRemover = mesa.getParticipantes().stream()
                .filter(j -> j.getCpf().equals(cpfJogador))
                .findFirst()
                .orElse(null);

        if (jogadorParaRemover != null) {
            mesa.removerParticipante(jogadorParaRemover);
            System.out.println("Jogador removido com sucesso!");
        } else {
            System.out.println("Jogador não encontrado nesta mesa.");
        }
    }
    
    private boolean excluirMesa(Mesa mesa) {
        String confirmacao = Leitura.entDados("Tem certeza que deseja excluir a mesa '" + mesa.getNome() + "'? (S/N): ");
        if (confirmacao.equalsIgnoreCase("S")) {
            sistema.getMesas().remove(mesa);
            System.out.println("Mesa excluída com sucesso.");
            return true;
        }
        return false;
    }

    private void verTodasAsMesas() {
        System.out.println("\n--- TODAS AS MESAS DO SISTEMA ---");
        if (sistema.getMesas().isEmpty()) System.out.println("Nenhuma mesa disponível.");
        else sistema.getMesas().forEach(m -> System.out.println(m.toString()));
    }
}