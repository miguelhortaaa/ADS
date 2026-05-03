package domain.cartoesdecredito;

import monstercard.MonsterCardAPI;
import monstercard.Card;

public class MonsterCardAdapter implements ISistemaDeCartoesDeCreditoAdapter {
	
    private MonsterCardAPI api = new MonsterCardAPI();
    
    
    @Override
    public boolean validar(String num, int ccv, int mes, int ano) {
        Card c = new Card(num, String.valueOf(ccv), String.valueOf(mes), String.valueOf(ano));
        return api.isValid(c);
    }

    @Override
    public boolean cativar(String num, int ccv, int mes, int ano, double qt) {
        Card c = new Card(num, String.valueOf(ccv), String.valueOf(mes), String.valueOf(ano));
        api.block(c, qt);
        return true;
    }

    @Override
    public boolean retirar(String num, int ccv, int mes, int ano, double qt) {
        Card c = new Card(num, String.valueOf(ccv), String.valueOf(mes), String.valueOf(ano));
        api.charge(c, qt);
        return true;
    }
}