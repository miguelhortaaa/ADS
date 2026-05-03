package domain.core.lugares.alocacao;

import domain.core.lugares.Grelha;
import domain.core.lugares.Lugar;
import domain.core.lugares.TipoDeLugar;
import domain.core.reservas.CatalogoReservas;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Optional;

/**
 * Encontra e retorna um lugar disponível conforme a estratégia implementada.
 * 
 * @param g Grelha onde procurar o lugar
 * @param tp Tipo de lugar desejado
 * @param d Data para verificação de disponibilidade
 * @param t Hora para verificação de disponibilidade
 * @param cr Catálogo de reservas para verificar conflitos
 * @return Um Optional contendo o lugar encontrado ou vazio se não houver disponível
 * @requires g != null && tp != null && d != null && t != null && cr != null
 * @ensures \result != null && 
 *          (\result.isPresent() ==> 
 *           \result.get().isDisponivel(d, t, cr) && 
 *           \result.get().getTipo().equals(tp))
 */
public interface IEncontrarLugarStrategy {
    Optional<Lugar> getLugar(Grelha g, TipoDeLugar tp, LocalDate d, LocalTime t, CatalogoReservas cr);
}
