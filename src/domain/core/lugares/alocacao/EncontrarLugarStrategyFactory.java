package domain.core.lugares.alocacao;

import java.lang.reflect.Constructor;

import domain.Configuration;

public class EncontrarLugarStrategyFactory {
    private static EncontrarLugarStrategyFactory INSTANCE = new EncontrarLugarStrategyFactory();
    
    private EncontrarLugarStrategyFactory() {}
    
    /**
     * Retorna a instância única desta fábrica (Singleton).
     * 
     * @return A instância única da fábrica
     * @ensures \result != null
     */
    public static EncontrarLugarStrategyFactory getInstance() {
        return INSTANCE;
    }
    
    /**
     * Cria e retorna uma estratégia de alocação de lugares.
     * 
     * @return Instância da estratégia configurada ou fallback padrão
     * @ensures \result != null
     */
    public IEncontrarLugarStrategy getEncontrarLugarStrategy() {
        String strategyClassName = Configuration.getInstance().valorPropriedade("encontrarLugarStrategy");
        try {
            Class<?> strategyClass = Class.forName(strategyClassName);
            Constructor<?> constructor = strategyClass.getConstructor();
            return (IEncontrarLugarStrategy) constructor.newInstance();
        } catch (Exception e) {
            return new LugarAleatorioStrategy();
        }
    }
}