// seus nomes: Pedro Lucas Sales Larini RA:2767147

import java.time.DayOfWeek;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class Sala {
    private static final int HORA_INICIO = 8;
    private static final int HORA_FIM = 27;
    private static final int TOTAL_SLOTS = HORA_FIM - HORA_INICIO + 1;

    private static final List<Sala> todasSalas = new ArrayList<>();

    private final int id;
    private String nome;
    // EnumMap é uma excelente escolha aqui!
    private final Map<DayOfWeek, boolean[]> reservasPorDia;

    public Sala(int id, String nome) {
        this.id = id;
        this.nome = nome != null ? nome : ("Sala-" + id);
        this.reservasPorDia = new EnumMap<>(DayOfWeek.class);
        // Inicializa o mapa com um array de 'false' (livre) para cada dia da semana
        for (DayOfWeek d : DayOfWeek.values()) {
            boolean[] arr = new boolean[TOTAL_SLOTS];
            Arrays.fill(arr, false);
            reservasPorDia.put(d, arr);
        }
    }

    //Sobrecarga
    public Sala(String nome) { this(todasSalas.size() + 1, nome); }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { if (nome != null) this.nome = nome; }
    public static List<Sala> getTodasSalas() { return todasSalas; }

    public static Sala criarSala(String nome) {
        Sala s = new Sala(nome);
        todasSalas.add(s);
        return s;
    }

    private static int horaParaIndice(int hora) { return hora - HORA_INICIO; }

    private static void validarIntervaloHoras(int startHour, int endHour) {
        if (startHour < HORA_INICIO || startHour > HORA_FIM ||
            endHour < HORA_INICIO || endHour > HORA_FIM)
            throw new IllegalArgumentException("Horas inválidas. Use entre " + HORA_INICIO + " e " + HORA_FIM + ".");
        if (startHour >= endHour) throw new IllegalArgumentException("Hora inicial deve ser menor que a final.");
    }

   
    /**
     * Converte uma String (ex: "Segunda", "sabado", "TER") para o DayOfWeek.
     * @param dia A String digitada pelo usuário.
     * @return O DayOfWeek correspondente.
     * @throws IllegalArgumentException Se a string não for um dia válido.
     */
    public static DayOfWeek parseDiaSemana(String dia) throws IllegalArgumentException {
        if (dia == null || dia.trim().isEmpty()) {
            throw new IllegalArgumentException("Dia da semana não pode ser vazio.");
        }

        // Limpa a string para facilitar a comparação
        String diaLimpo = dia.toLowerCase()
                             .replace("-feira", "")
                             .replace("á", "a") // Remove acento de "sábado"
                             .trim();

        switch (diaLimpo) {
            case "segunda":
            case "seg":
                return DayOfWeek.MONDAY;
            case "terca":
            case "ter":
                return DayOfWeek.TUESDAY;
            case "quarta":
            case "qua":
                return DayOfWeek.WEDNESDAY;
            case "quinta":
            case "qui":
                return DayOfWeek.THURSDAY;
            case "sexta":
            case "sex":
                return DayOfWeek.FRIDAY;
            case "sabado":
            case "sab":
                return DayOfWeek.SATURDAY;
            case "domingo":
            case "dom":
                return DayOfWeek.SUNDAY;
            default:
                // Se não encontrar, lança uma exceção que o PainelMestre irá capturar
                throw new IllegalArgumentException("Dia da semana inválido: '" + dia + "'.");
        }
    }
   
    public boolean estaDisponivel(DayOfWeek dia, int startHour, int endHour) {
        validarIntervaloHoras(startHour, endHour);
        boolean[] arr = reservasPorDia.get(dia); // Pega o array de horários do dia correto
        int s = horaParaIndice(startHour), e = horaParaIndice(endHour);
        for (int i = s; i < e; i++) if (arr[i]) return false;
        return true;
    }

    //Sobrescrita
    public void reservar(DayOfWeek dia, int startHour, int endHour) throws DominioException {
        validarIntervaloHoras(startHour, endHour);
        if (!estaDisponivel(dia, startHour, endHour)) throw new DominioException("Intervalo não disponível nesta sala para " + dia);
        boolean[] arr = reservasPorDia.get(dia);
        int s = horaParaIndice(startHour), e = horaParaIndice(endHour);
        for (int i = s; i < e; i++) arr[i] = true;
    }

    public void cancelarReserva(DayOfWeek dia, int startHour, int endHour) {
        validarIntervaloHoras(startHour, endHour);
        boolean[] arr = reservasPorDia.get(dia);
        int s = horaParaIndice(startHour), e = horaParaIndice(endHour);
        for (int i = s; i < e; i++) arr[i] = false;
    }

    public static List<Sala> getSalasDisponiveis(DayOfWeek dia, int startHour, int endHour) {
        List<Sala> disponiveis = new ArrayList<>();
        validarIntervaloHoras(startHour, endHour); // Valida as horas antes de iterar
        for (Sala s : todasSalas) if (s.estaDisponivel(dia, startHour, endHour)) disponiveis.add(s);
        return disponiveis;
    }

    public String horariosDisponiveisString(DayOfWeek dia) {
        StringBuilder sb = new StringBuilder();
        boolean[] arr = reservasPorDia.get(dia); // Pega o array do dia
        boolean em = false; int inicio = -1;
        for (int idx = 0; idx < TOTAL_SLOTS; idx++) {
            if (!arr[idx]) { // Se está livre
                if (!em) { em = true; inicio = idx; } // Começa um bloco livre
            } else { // Se está ocupado
                if (em) { // Se estava em um bloco livre, fecha ele
                    int hi = inicio + HORA_INICIO, hf = idx + HORA_INICIO;
                    sb.append(formatHora(hi)).append("-").append(formatHora(hf)).append(", ");
                    em = false;
                }
            }
        }
        // Se terminou o loop e ainda estava em um bloco livre
        if (em) { int hi = inicio + HORA_INICIO, hf = TOTAL_SLOTS + HORA_INICIO; sb.append(formatHora(hi)).append("-").append(formatHora(hf)).append(", "); }
        if (sb.length() >= 2) sb.setLength(sb.length() - 2); // Remove a última vírgula
        return sb.toString();
    }

    private static String formatHora(int h) { 
        int hh = h; 
        if (hh >= 24) hh -= 24; 
        return String.format("%02d:00", hh); 
    }

    //Sobrescrita
    @Override
    public String toString() { 
        // Não é mais útil mostrar a disponibilidade aqui, pois depende do dia
        return "Sala{id=" + id + ", nome='" + nome + "'}"; 
    }
}
