package domain.handlers;

import domain.Configuration;
import domain.api.IReservarLugarHandler;
import domain.api.exceptions.DoesNotExistException;
import domain.api.exceptions.InvalidCreditCardException;
import domain.api.wrappers.Combinacao;
import domain.core.lugares.CatalogoGrelhas;
import domain.core.lugares.CatalogoTiposDeLugar;
import domain.core.lugares.Grelha;
import domain.core.lugares.Lugar;
import domain.core.lugares.TipoDeLugar;
import domain.core.reservas.CatalogoReservas;
import domain.core.reservas.LinhaReserva;
import domain.core.reservas.Pagamento;
import domain.core.reservas.Reserva;
import domain.core.utilizadores.CatalogoUtilizadores;
import domain.core.utilizadores.ClienteFinal;
import domain.core.utilizadores.Utilizador;
import domain.cartoesdecredito.ISistemaDeCartoesDeCreditoAdapter;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import domain.api.exceptions.LugarJaSelecionadoException;

public class ReservarLugarHandler implements IReservarLugarHandler {
    private Utilizador utilizador;
    private CatalogoGrelhas catGrelhas;
    private CatalogoTiposDeLugar catTipos;
    private CatalogoReservas catReservas;
    private CatalogoUtilizadores catUtilizadores;
    private ISistemaDeCartoesDeCreditoAdapter creditCardSystem;
    private ClienteFinal cliente;
    private LocalDate data;
    private LocalTime hora;
    private List<Lugar> lugaresReservados;
    private Reserva reservaAtual;

    public ReservarLugarHandler(Utilizador utilizador, CatalogoGrelhas catGrelhas,
                                CatalogoTiposDeLugar catTipos, CatalogoReservas catReservas,
                                CatalogoUtilizadores catUtilizadores,
                                ISistemaDeCartoesDeCreditoAdapter creditCardSystem) {
        this.utilizador = utilizador;
        this.catGrelhas = catGrelhas;
        this.catTipos = catTipos;
        this.catReservas = catReservas;
        this.catUtilizadores = catUtilizadores;
        this.creditCardSystem = creditCardSystem;
        this.lugaresReservados = new ArrayList<>();
    }

    @Override
    public void indicarCliente(String nCli) throws DoesNotExistException {
        this.cliente = catUtilizadores.getCliente(nCli)
                .orElseThrow(() -> new DoesNotExistException("Cliente não existe"));
    }

    @Override
    public Iterable<Combinacao> indicarDataHora(LocalDate date, LocalTime time) {
        this.data = date;
        this.hora = time;
        this.lugaresReservados.clear();
        this.reservaAtual = new Reserva("R" + catReservas.getProximoCodigo(),
                cliente != null ? cliente : (ClienteFinal) utilizador,
                date, time);

        List<Combinacao> combinacoes = new ArrayList<>();
        for (Grelha grelha : catGrelhas.getGrelhas()) {
            for (TipoDeLugar tipo : catTipos.getTipos()) {
                long disponibilidade = grelha.getLugares().stream()
                        .filter(l -> l.getTipo().equals(tipo) &&
                                l.isDisponivel(date, time, this.catReservas) &&
                                !this.lugaresReservados.contains(l))
                        .count();

                if (disponibilidade > 0) {
                    combinacoes.add(new Combinacao(
                            grelha.getDesignacao(),
                            tipo.getDesig(),
                            tipo.getPreco() * grelha.getIndicePreco()
                    ));
                }
            }
        }
        return combinacoes;
    }


    @Override
    public String indicarCombinacao(String grelha, String tipoDeLugar) throws DoesNotExistException, LugarJaSelecionadoException {
        Grelha g = catGrelhas.getGrelha(grelha)
                .orElseThrow(() -> new DoesNotExistException("Grelha '" + grelha + "' não existe"));
        TipoDeLugar t = catTipos.getTipo(tipoDeLugar)
                .orElseThrow(() -> new DoesNotExistException("Tipo de lugar '" + tipoDeLugar + "' não existe"));

        Optional<Lugar> lugarOpt = g.getLugares().stream()
                .filter(l -> l.getTipo().equals(t) &&
                        l.isDisponivel(data, hora, this.catReservas) &&
                        !lugaresReservados.contains(l))
                .findFirst();

        if (!lugarOpt.isPresent()) {
            throw new DoesNotExistException("Não há mais lugares do tipo '" + tipoDeLugar +
                    "' disponíveis na grelha '" + grelha +
                    "' para esta data e hora (considerando reservas confirmadas e lugares já selecionados nesta sessão).");
        }

        Lugar lugar = lugarOpt.get();

        if (lugaresReservados.contains(lugar)) {
            throw new LugarJaSelecionadoException("Erro de lógica: O lugar " + lugar.toString() + " já foi selecionado para esta reserva, apesar da filtragem.");
        }

        lugar.reservar(data, hora);
        lugaresReservados.add(lugar);
        if (this.reservaAtual == null) {
            throw new IllegalStateException("Não existe uma reserva atual para adicionar lugares.");
        }
        reservaAtual.adicionarLugar(lugar);

        return lugar.toString();
    }


    @Override
    public void terminarLugares() {}

    @Override
    public double indicarCC(String num, int ccv, int mes, int ano) throws InvalidCreditCardException {
        if (this.reservaAtual == null) {
            throw new IllegalStateException("Não existe uma reserva atual para processar o pagamento.");
        }
        if (this.reservaAtual.getLinhas().isEmpty()) {
            throw new IllegalStateException("Não é possível processar o pagamento para uma reserva sem lugares.");
        }
        if (!creditCardSystem.validar(num, ccv, mes, ano)) {
            throw new InvalidCreditCardException("Cartão de crédito inválido");
        }

        double valor = reservaAtual.getSubtotal();
        boolean cativo = Configuration.getInstance().cativarDuranteReservas();

        if (cativo) {
            creditCardSystem.cativar(num, ccv, mes, ano, valor);
        } else {
            creditCardSystem.retirar(num, ccv, mes, ano, valor);
        }

        reservaAtual.adicionarPagamento(new Pagamento(num, valor, cativo));
        return valor;
    }

    @Override
    public String confirmarReserva() {
        if (this.reservaAtual == null) {
            throw new IllegalStateException("Não existe uma reserva ativa para confirmar.");
        }
        if (this.reservaAtual.getLinhas().isEmpty()){
            throw new IllegalStateException("Não é possível confirmar uma reserva sem lugares selecionados.");
        }
        if (this.reservaAtual.getValorEmFalta() > 0 && this.reservaAtual.getPagamentos().isEmpty()){
            throw new IllegalStateException("Não é possível confirmar a reserva. Pagamento não foi processado.");
        }


        catReservas.adicionarReserva(reservaAtual);
        String codigoReserva = reservaAtual.getCodigo();
        Set<Grelha> grelhasEnvolvidasNaReserva = new HashSet<>();
        for (LinhaReserva linha : reservaAtual.getLinhas()) {
            if (linha.getLugar() != null && linha.getLugar().getGrelha() != null) {
                grelhasEnvolvidasNaReserva.add(linha.getLugar().getGrelha());
            }
        }

        for (Grelha grelha : grelhasEnvolvidasNaReserva) {
            grelha.notificarReservaConfirmada();
        }
        this.lugaresReservados.clear();
        this.reservaAtual = null;
        this.data = null;
        this.hora = null;

        return codigoReserva;
    }
}