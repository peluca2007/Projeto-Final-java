//Pedro Lucas Sales Larini RA:2767147
import java.time.DayOfWeek;
import java.util.List;
import java.util.stream.Collectors;

public class PainelMestre {
    private Mestre mestreLogado;
    private Principal sistema;

    // Construtor implementado
    public PainelMestre(Mestre mestreLogado, Principal sistema) {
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
            System.out.println("4. Ver Todos os Jogadores do Sistema");
            System.out.println("5. Sair");
            opcao = Leitura.entDados("Escolha uma opção: ");

            switch (opcao) {
                case "1": criarMesa(); break;
                case "2": gerenciarMinhasMesas(); break;
                case "3": verTodasAsMesas(); break;
                case "4": listarTodosJogadores(); break;
                case "5": System.out.println("Saindo do painel do mestre."); break;
                default: System.out.println("Opção inválida.");
            }
        } while (!opcao.equals("5"));
    }

    private void criarMesa() {
        System.out.println("\n--- CRIAÇÃO DE NOVA MESA ---");
        try {
            String nomeMesa = Leitura.entDados("Nome da mesa: ");
            String sistemaRpg = Leitura.entDados("Sistema de RPG: ");
            int maxJogadores = Integer.parseInt(Leitura.entDados("Máximo de jogadores: "));
            int idadeMinima = Integer.parseInt(Leitura.entDados("Idade mínima para participar: "));

            DayOfWeek dia = Sala.parseDiaSemana(Leitura.entDados("Insira o dia da semana (ex: Segunda): "));

            System.out.println("Insira o horário de início (entre 8 e 27 — 8=08:00, 24=00:00, 27=03:00):");
            int start = Integer.parseInt(Leitura.entDados("Hora inicial (ex: 16 para 16:00): "));
            int end = Integer.parseInt(Leitura.entDados("Hora final (ex: 18 para 18:00): "));

            if (start < 8 || start > 27 || end < 8 || end > 27 || start >= end) {
                System.out.println("Intervalo de horas inválido. Operação cancelada.");
                return;
            }

            List<Sala> disponiveis = Sala.getSalasDisponiveis(dia, start, end);
            if (disponiveis.isEmpty()) {
                System.out.println("Nenhuma sala disponível neste horário. Cancelando criação de mesa.");
                return;
            }

            System.out.println("Salas disponíveis neste dia e horário:");
            for (Sala s : disponiveis) {
                System.out.println(s.getId() + ") " + s.getNome() + " — Horários livres nesse dia: " + s.horariosDisponiveisString(dia));
            }

            int salaId = Integer.parseInt(Leitura.entDados("Escolha o ID da sala desejada: "));
            Sala escolha = Sala.getTodasSalas().stream().filter(s -> s.getId() == salaId).findFirst().orElse(null);
            if (escolha == null) {
                System.out.println("Sala inválida. Cancelando criação.");
                return;
            }

            if (!escolha.estaDisponivel(dia, start, end)) {
                System.out.println("Sala escolhida não está mais disponível para este horário. Cancelando.");
                return;
            }

            String modeloPag = Leitura.entDados("Quem pagará a reserva? (1) Mestre ou (2) Jogadores? ");
            String modeloPagamento = (modeloPag.equals("1")) ? "Mestre" : "Jogadores";

            escolha.reservar(dia, start, end);

            Mesa novaMesa = new Mesa(
                    sistema.getMesas().size() + 1,
                    nomeMesa,
                    sistemaRpg,
                    this.mestreLogado,
                    maxJogadores,
                    idadeMinima,
                    escolha,
                    start,
                    end,
                    dia,
                    modeloPagamento
            );

            sistema.getMesas().add(novaMesa);
            System.out.println("Mesa '" + nomeMesa + "' criada e sala '" + escolha.getNome() + "' reservada para " + dia + " " + formatHora(start) + "-" + formatHora(end) + "!");
        } catch (NumberFormatException e) {
            System.out.println("Erro: Entrada inválida para um campo numérico.");
        } catch (DominioException e) {
            System.out.println("Erro ao reservar sala: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private String formatHora(int h) {
        int hh = h;
        if (hh >= 24) hh -= 24;
        return String.format("%02d:00", hh);
    }

    private void gerenciarMinhasMesas() {
        List<Mesa> minhasMesas = sistema.getMesas().stream().filter(mesa -> mestreLogado.equals(mesa.getDono())).collect(Collectors.toList());
        if (minhasMesas.isEmpty()) { System.out.println("Você ainda não criou nenhuma mesa."); return; }
        System.out.println("\n--- MINHAS MESAS ---");
        for (int i = 0; i < minhasMesas.size(); i++) System.out.println((i + 1) + ". " + minhasMesas.get(i).toString());

        try {
            int escolha = Integer.parseInt(Leitura.entDados("Escolha uma mesa para gerenciar (ou 0 para voltar): "));
            if (escolha > 0 && escolha <= minhasMesas.size()) menuGerenciamento(minhasMesas.get(escolha - 1));
        } catch (NumberFormatException e) { System.out.println("Entrada inválida."); }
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
            try { mesa.adicionarParticipante((Jogador) p); System.out.println("Jogador " + p.getNome() + " adicionado à mesa!"); }
            catch (DominioException e) { System.out.println(e.getMessage()); }
        } else System.out.println("CPF não encontrado ou não pertence a um jogador.");
    }

    private void removerJogador(Mesa mesa) {
        String cpfJogador = Leitura.entDados("Digite o CPF do jogador a ser removido: ");
        Jogador jogadorParaRemover = mesa.getParticipantes().stream().filter(j -> j.getCpf().equals(cpfJogador)).findFirst().orElse(null);
        if (jogadorParaRemover != null) { mesa.removerParticipante(jogadorParaRemover); System.out.println("Jogador removido com sucesso!"); }
        else System.out.println("Jogador não encontrado nesta mesa.");
    }

    private boolean excluirMesa(Mesa mesa) {
        String confirmacao = Leitura.entDados("Tem certeza que deseja excluir a mesa '" + mesa.getNome() + "'? (S/N): ");
        if (confirmacao.equalsIgnoreCase("S")) {
            if (mesa.getSala() != null && mesa.getDiaSemana() != null) {
                mesa.getSala().cancelarReserva(mesa.getDiaSemana(), mesa.getStartHour(), mesa.getEndHour());
            }   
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

    private void listarTodosJogadores() {
        System.out.println("\n--- LISTA DE TODOS OS JOGADORES ---");
        List<Pessoa> todasPessoas = sistema.getPessoas();
        if (todasPessoas.isEmpty()) { System.out.println("Nenhuma pessoa cadastrada."); return; }
        int count = 0;
        for (Pessoa p : todasPessoas) { if (p instanceof Jogador) { p.exibirDetalhes(); count++; } }
        if (count == 0) System.out.println("Nenhum jogador cadastrado no sistema.");
    }
}