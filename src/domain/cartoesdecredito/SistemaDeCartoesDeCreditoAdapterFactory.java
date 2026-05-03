package domain.cartoesdecredito;

import java.lang.reflect.Constructor;

import domain.Configuration;

public class SistemaDeCartoesDeCreditoAdapterFactory {
    private static SistemaDeCartoesDeCreditoAdapterFactory INSTANCE = new SistemaDeCartoesDeCreditoAdapterFactory();
    
    private SistemaDeCartoesDeCreditoAdapterFactory() {}
    
    public static SistemaDeCartoesDeCreditoAdapterFactory getInstance() {
        return INSTANCE;
    }
    
    public ISistemaDeCartoesDeCreditoAdapter getSistemaDeCartoesDeCreditoAdapter() {
        String adapterClassName = Configuration.getInstance().valorPropriedade("cartaoAdapter");
        try {
            Class<?> adapterClass = Class.forName(adapterClassName);
            Constructor<?> constructor = adapterClass.getConstructor();
            return (ISistemaDeCartoesDeCreditoAdapter) constructor.newInstance();
        } catch (Exception e) {
            return new SistemaDeCartoesDeCreditoDummy();
        }
    }
}