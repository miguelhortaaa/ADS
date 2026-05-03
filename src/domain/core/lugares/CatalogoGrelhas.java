package domain.core.lugares;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class CatalogoGrelhas {
    private Map<String, Grelha> grelhas;
    
    public CatalogoGrelhas() {
        this.grelhas = new HashMap<>();
    }

    public void adicionarGrelha(Grelha grelha) {
        grelhas.put(grelha.getDesignacao(), grelha);
    }
    
    /**
     * Obtém uma grelha pelo seu nome de designação.
     * 
     * @param designacao A designação da grelha a ser recuperada
     * @return Um Optional contendo a grelha encontrada, ou vazio se não existir
     * @requires designacao != null
     * @ensures \result != null && 
     *          (\result.isPresent() == grelhas.containsKey(designacao))
     */
    public Optional<Grelha> getGrelha(String designacao) {
        return Optional.ofNullable(grelhas.get(designacao));
    }
    
    /**
     * Retorna uma lista com todas as grelhas do catálogo.
     * 
     * @return Uma lista imutável contendo todas as grelhas
     * @ensures \result != null &&
     *          \result.size() == grelhas.size() &&
     *          \result.containsAll(grelhas.values())
     */
    public List<Grelha> getGrelhas() {
        return new ArrayList<>(grelhas.values());
    }
}