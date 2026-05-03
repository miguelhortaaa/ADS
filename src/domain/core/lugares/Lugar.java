package domain.core.lugares;

import domain.core.reservas.CatalogoReservas; 
import domain.core.reservas.LinhaReserva;
import domain.core.reservas.Reserva;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Objects;

public class Lugar {
    private int linha;
    private int coluna;
    private TipoDeLugar tipo;
    private Grelha grelha;

    public Lugar(int linha, int coluna, TipoDeLugar tipo, Grelha grelha) {
        this.linha = linha;
        this.coluna = coluna;
        this.tipo = tipo;
        this.grelha = grelha;
    }

    /**
     * Verifica se o lugar está disponível para uma dada data e hora,
     * consultando o catálogo de reservas confirmadas.
     * @param data A data da reserva.
     * @param hora A hora da reserva.
     * @param catalogoReservas O catálogo de todas as reservas confirmadas.
     * @return true se o lugar estiver disponível, false caso contrário.
     */
    public boolean isDisponivel(LocalDate data, LocalTime hora, CatalogoReservas catalogoReservas) {
        if (catalogoReservas == null) {
           System.err.println("AVISO: CatalogoReservas não foi fornecido para Lugar.isDisponivel. Assumindo lugar como disponível.");
            return true;
        }

        for (Reserva r : catalogoReservas.getTodasAsReservasConfirmadas()) {
            if (r.getData().equals(data) && r.getHora().equals(hora)) {
                for (LinhaReserva lr : r.getLinhas()) {
                    if (lr.getLugar().equals(this)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    /**
     * Notifica a grelha que este lugar foi selecionado (ou manipulado)
     * no contexto de uma operação de reserva atual.
     * Não altera o estado de disponibilidade persistente do lugar.
     */
    public void reservar(LocalDate data, LocalTime hora) {
       
        if (this.grelha != null) {
            this.grelha.notificarReserva(this);
        }
    }

    public int getLinha() {
        return linha;
    }

    public int getColuna() {
        return coluna;
    }

    public TipoDeLugar getTipo() {
        return tipo;
    }

    public void setTipo(TipoDeLugar tipo) {
        this.tipo = tipo;
    }

    public Grelha getGrelha() {
        return grelha;
    }

    @Override
    public String toString() {
        return tipo.getDesig() + ":" + linha + "," + coluna;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Lugar lugar = (Lugar) o;
        return linha == lugar.linha &&
                coluna == lugar.coluna &&
                Objects.equals(grelha, lugar.grelha);
    }

    @Override
    public int hashCode() {
        return Objects.hash(linha, coluna, grelha);
    }
}