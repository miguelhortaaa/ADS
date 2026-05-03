package domain.handlers;

import domain.api.IConcluirReservaHandler;
import domain.api.exceptions.DoesNotExistException;
import domain.api.exceptions.InvalidCreditCardException;
import domain.core.reservas.CatalogoReservas;
import domain.core.reservas.Pagamento;
import domain.core.reservas.Reserva;
import domain.core.utilizadores.Utilizador;
import domain.cartoesdecredito.ISistemaDeCartoesDeCreditoAdapter;

public class ConcluirReservaHandler implements IConcluirReservaHandler {
    private Utilizador utilizador;
    private CatalogoReservas catReservas;
    private ISistemaDeCartoesDeCreditoAdapter creditCardSystem;
    private Reserva reservaAtual;
    
    public ConcluirReservaHandler(Utilizador utilizador, CatalogoReservas catReservas,
                                ISistemaDeCartoesDeCreditoAdapter creditCardSystem) {
        this.utilizador = utilizador;
        this.catReservas = catReservas;
        this.creditCardSystem = creditCardSystem;
    }

    @Override
    public double confirmarValorEmFalta(String codRes) throws DoesNotExistException {
        this.reservaAtual = catReservas.getReserva(codRes)
            .orElseThrow(() -> new DoesNotExistException("Reserva não existe"));
        return reservaAtual.getValorEmFalta();
    }

    @Override
    public void indicarCC(String num, int ccv, int mes, int ano) throws InvalidCreditCardException {
        if (!creditCardSystem.validar(num, ccv, mes, ano)) {
            throw new InvalidCreditCardException("Cartão de crédito inválido");
        }
        
        double valor = reservaAtual.getValorEmFalta();
        creditCardSystem.retirar(num, ccv, mes, ano, valor);
        reservaAtual.adicionarPagamento(new Pagamento(num, valor, false));
    }
}