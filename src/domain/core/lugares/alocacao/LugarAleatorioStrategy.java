package domain.core.lugares.alocacao;

import domain.core.lugares.Grelha;
import domain.core.lugares.Lugar;
import domain.core.lugares.TipoDeLugar;
import domain.core.reservas.CatalogoReservas;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;
import java.util.Random;

public class LugarAleatorioStrategy implements IEncontrarLugarStrategy {
    private Random random = new Random();

    @Override
    public Optional<Lugar> getLugar(Grelha g, TipoDeLugar tp, LocalDate d, LocalTime t, CatalogoReservas cr) {
        List<Lugar> lugaresDisponiveis = g.getLugaresDisponiveis(tp, d, t, cr);
        if (lugaresDisponiveis.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(lugaresDisponiveis.get(random.nextInt(lugaresDisponiveis.size())));
    }
}