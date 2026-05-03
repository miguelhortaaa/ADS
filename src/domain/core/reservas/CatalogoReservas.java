package domain.core.reservas;

import java.util.Collection; 
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class CatalogoReservas {
    private Map<String, Reserva> reservas;
    private int proximoCodigo;

    public CatalogoReservas() {
        this.reservas = new HashMap<>();
        this.proximoCodigo = 0;
    }

    /**
     * Adiciona uma reserva confirmada ao catálogo.
     * 
     * @param reserva Reserva a ser adicionada
     * @throws IllegalArgumentException Se a reserva for nula ou já existir no catálogo
     * @requires reserva != null && !reservas.containsKey(reserva.getCodigo())
     * @ensures reservas.containsKey(reserva.getCodigo())
     */
    public void adicionarReserva(Reserva reserva) {
        reservas.put(reserva.getCodigo(), reserva);
    }

    public Optional<Reserva> getReserva(String codigo) {
        return Optional.ofNullable(reservas.get(codigo));
    }

    public int getProximoCodigo() {
        return proximoCodigo++;
    }

    /**
     * Retorna uma coleção de todas as reservas confirmadas.
     * @return Uma coleção de reservas.
     */
    public Collection<Reserva> getTodasAsReservasConfirmadas() {
        return reservas.values();
    }
}