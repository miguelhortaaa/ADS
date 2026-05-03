package domain.core.lugares;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Collection;
import java.util.Collections;

public class CatalogoTiposDeLugar {
    private Map<String, TipoDeLugar> tipos = new HashMap<>();
    private Optional<TipoDeLugar> tipoPadrao = Optional.empty();
    
    public void criarTipoDeLugar(String desig, String desc, double preco, boolean padrao) {
        TipoDeLugar t = new TipoDeLugar(desig, desc, preco);
        tipos.put(desig, t);
        if (padrao) tipoPadrao = Optional.of(t);
    }

    /**
     * Retorna o tipo de lugar padrão, se existir.
     * 
     * @return Optional contendo o tipo padrão ou vazio se não definido
     * @ensures \result != null
     */
    public Optional<TipoDeLugar> getPadrao() {
        return tipoPadrao;
    }

    /**
     * Obtém um tipo de lugar pela sua designação.
     * 
     * @param desig Designação do tipo a ser recuperado
     * @return Optional contendo o tipo encontrado ou vazio se não existir
     * @requires desig != null
     * @ensures \result != null
     */
    public Optional<TipoDeLugar> getTipo(String desig) {
        return Optional.ofNullable(tipos.get(desig));
    }
    
    /**
     * Retorna uma visão imutável de todos os tipos registrados.
     * 
     * @return Coleção não modificável dos tipos de lugares
     * @ensures \result != null && \result.size() == tipos.size()
     */
    public Collection<TipoDeLugar> getTipos() {
        return Collections.unmodifiableCollection(tipos.values());
    }
}