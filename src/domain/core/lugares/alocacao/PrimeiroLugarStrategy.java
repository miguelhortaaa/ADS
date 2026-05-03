package domain.core.lugares.alocacao;

import domain.core.lugares.Grelha;
import domain.core.lugares.Lugar;
import domain.core.lugares.TipoDeLugar;
import domain.core.reservas.CatalogoReservas;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

public class PrimeiroLugarStrategy implements IEncontrarLugarStrategy {

    @Override
    public Optional<Lugar> getLugar(Grelha g, TipoDeLugar tp, LocalDate d, LocalTime t, CatalogoReservas cr) {
        List<Lugar> lugaresDisponiveis = g.getLugaresDisponiveis(tp, d, t, cr);
        return lugaresDisponiveis.isEmpty() ? Optional.empty() : Optional.of(lugaresDisponiveis.get(0));
    }
}
