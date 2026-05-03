package domain.core.lugares.alocacao;

import domain.core.lugares.Grelha;
import domain.core.lugares.Lugar;
import domain.core.lugares.TipoDeLugar;
import domain.core.reservas.CatalogoReservas;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

public class LugarMaisAfastadoStrategy implements IEncontrarLugarStrategy {
    @Override
    public Optional<Lugar> getLugar(Grelha g, TipoDeLugar tp, LocalDate d, LocalTime t, CatalogoReservas cr) {
        List<Lugar> lugaresDisponiveis = g.getLugaresDisponiveis(tp, d, t, cr);
        if (lugaresDisponiveis.isEmpty()) {
            return Optional.empty();
        }

        Lugar melhorLugar = null;
        double maiorDistancia = -1;

        List<Lugar> lugaresOcupados = g.getLugaresOcupados(d, t, cr);

        for (Lugar lugar : lugaresDisponiveis) {
            double distanciaTotal = calcularDistanciaTotal(lugar, lugaresOcupados);
            if (distanciaTotal > maiorDistancia) {
                maiorDistancia = distanciaTotal;
                melhorLugar = lugar;
            }
        }

        return Optional.ofNullable(melhorLugar);
    }

    private double calcularDistanciaTotal(Lugar lugar, List<Lugar> lugaresOcupados) {
        double total = 0;
        for (Lugar ocupado : lugaresOcupados) {
            total += Math.sqrt(Math.pow(lugar.getLinha() - ocupado.getLinha(), 2) +
                    Math.pow(lugar.getColuna() - ocupado.getColuna(), 2));
        }
        return total;
    }
}
