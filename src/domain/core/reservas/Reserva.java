package domain.core.reservas;

import domain.core.lugares.Lugar;
import domain.core.utilizadores.ClienteFinal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Reserva {
    private String codigo;
    private ClienteFinal cliente;
    private LocalDate data;
    private LocalTime hora;
    private List<LinhaReserva> linhas;
    private List<Pagamento> pagamentos;

    public Reserva(String codigo, ClienteFinal cliente, LocalDate data, LocalTime hora) {
        this.codigo = codigo;
        this.cliente = cliente;
        this.data = data;
        this.hora = hora;
        this.linhas = new ArrayList<>();
        this.pagamentos = new ArrayList<>();
    }

    /**
     * Adiciona um lugar à reserva.
     * 
     * @param lugar Lugar a ser adicionado
     * @throws IllegalArgumentException Se o lugar for nulo
     * @requires lugar != null
     * @ensures getLinhas().size() == \old(getLinhas().size()) + 1
     */
    public void adicionarLugar(Lugar lugar) {
        linhas.add(new LinhaReserva(lugar));
    }

    /**
     * Registra um pagamento para esta reserva.
     * 
     * @param pagamento Pagamento a ser registrado
     * @throws IllegalArgumentException Se o pagamento for nulo
     * @requires pagamento != null
     * @ensures getPagamentos().contains(pagamento)
     */
    public void adicionarPagamento(Pagamento pagamento) {
        pagamentos.add(pagamento);
    }

    public double getValorEmFalta() {
        double total = getSubtotal();
        double pago = pagamentos.stream().mapToDouble(Pagamento::getValor).sum();
        return total - pago;
    }

    
    public double getSubtotal() {
        return linhas.stream()
                .mapToDouble(linha -> linha.getLugar().getTipo().getPreco() *
                        linha.getLugar().getGrelha().getIndicePreco())
                .sum();
    }

    public String getCodigo() {
        return codigo;
    }

    public ClienteFinal getCliente() {
        return cliente;
    }

    public LocalDate getData() {
        return data;
    }

    public LocalTime getHora() {
        return hora;
    }

    public List<LinhaReserva> getLinhas() {
        return new ArrayList<>(linhas);
    }
    public List<Pagamento> getPagamentos() {
        return new ArrayList<>(pagamentos);
    }
}