package domain.core.reservas;

import domain.core.lugares.Lugar;

public class LinhaReserva {
    private Lugar lugar;
    
    public LinhaReserva(Lugar lugar) {
        this.lugar = lugar;
    }
    
    public Lugar getLugar() {
        return lugar;
    }
    
    public double getSubtotal() {
        return lugar.getTipo().getPreco() * lugar.getGrelha().getIndicePreco();
    }
}