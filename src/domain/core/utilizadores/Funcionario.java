package domain.core.utilizadores;

import domain.core.lugares.Grelha;
import domain.api.INotificacaoReceiver;
import domain.api.exceptions.FuncionarioJaAssociadoException;
import domain.api.exceptions.FuncionarioNaoAssociadoException;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Funcionario extends Utilizador implements PropertyChangeListener {
    private LocalTime horaEntrada;
    private LocalTime horaSaida;
    private List<INotificacaoReceiver> receivers;
    private List<Grelha> grelhasAssociadas;

    public Funcionario(String username, String password,
                       LocalTime horaEntrada, LocalTime horaSaida) {
        super(username, password);
        this.horaEntrada = horaEntrada;
        this.horaSaida = horaSaida;
        this.receivers = new ArrayList<>();
        this.grelhasAssociadas = new ArrayList<>();
    }

    /**
     * Associa o funcionário a uma grelha e registra um receiver para notificações.
     * 
     * @param grelha Grelha a ser associada
     * @param receiver Receiver para notificações (pode ser null)
     * @throws FuncionarioJaAssociadoException Se o funcionário já estiver associado à grelha
     * @throws IllegalArgumentException Se a grelha for nula
     * @requires grelha != null
     * @ensures grelhasAssociadas.contains(grelha) && 
     *          (receiver != null ==> receivers.contains(receiver))
     */
    public void associarGrelha(Grelha grelha, INotificacaoReceiver receiver) throws FuncionarioJaAssociadoException {
        if (grelhasAssociadas.contains(grelha)) {
            throw new FuncionarioJaAssociadoException("Funcionário já associado à grelha: " + grelha.getDesignacao());
        }
        grelha.addObserver(this);
        grelhasAssociadas.add(grelha);
        if (receiver != null && !receivers.contains(receiver)) {
            receivers.add(receiver);
        } else if (receiver != null && receivers.contains(receiver)) {}
    }

    /**
     * Desassocia o funcionário de uma grelha e remove o receiver.
     * 
     * @param grelha Grelha a ser desassociada
     * @param receiver Receiver a ser removido (pode ser null)
     * @throws FuncionarioNaoAssociadoException Se o funcionário não estiver associado à grelha
     * @throws IllegalArgumentException Se a grelha for nula
     * @requires grelha != null
     * @ensures !grelhasAssociadas.contains(grelha) && 
     *          (receiver != null ==> !receivers.contains(receiver))
     */
    public void desassociarGrelha(Grelha grelha, INotificacaoReceiver receiver) throws FuncionarioNaoAssociadoException {
        if (!grelhasAssociadas.contains(grelha)) {
            throw new FuncionarioNaoAssociadoException("Funcionário não está associado à grelha: " + grelha.getDesignacao());
        }
        grelha.removeObserver(this);
        grelhasAssociadas.remove(grelha);
        if (receiver != null) {
            receivers.remove(receiver);
        }
    }


    @Override
    public void propertyChange(PropertyChangeEvent evt) {
        if (Grelha.PROP_RESERVA_CONFIRMADA_NA_GRELHA.equals(evt.getPropertyName())) {
            if (evt.getNewValue() instanceof Grelha) {
                Grelha grelhaNotificada = (Grelha) evt.getNewValue();
                if (grelhasAssociadas.contains(grelhaNotificada)) {
                    String nomeFuncionario = this.getUsername();
                    String nomeGrelha = grelhaNotificada.getDesignacao();
                    String mensagem = "Olá " + nomeFuncionario + ", tens uma nova reserva na tua grelha " + nomeGrelha;

                    for (INotificacaoReceiver receiver : receivers) {
                        receiver.notificar(mensagem);
                    }
                }
            }
        } else if ("reserva".equals(evt.getPropertyName())) {
            String mensagemAntiga = (String) evt.getNewValue();
            receivers.forEach(r -> r.notificar(mensagemAntiga));
        }
    }

    /**
     * Verifica se o funcionário está atualmente em seu turno de trabalho.
     * 
     * @return true se o horário atual estiver entre horaEntrada e horaSaida, false caso contrário
     * @ensures \result == !LocalTime.now().isBefore(horaEntrada) && 
     *          !LocalTime.now().isAfter(horaSaida)
     */
    public boolean isNoTurno() {
        LocalTime agora = LocalTime.now();
        return !agora.isBefore(horaEntrada) && !agora.isAfter(horaSaida);
    }

    public LocalTime getHoraEntrada() {
        return horaEntrada;
    }

    public LocalTime getHoraSaida() {
        return horaSaida;
    }
}