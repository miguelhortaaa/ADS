package domain.core.lugares;

import domain.core.lugares.alocacao.EncontrarLugarStrategyFactory;
import domain.core.lugares.alocacao.IEncontrarLugarStrategy;
import domain.core.reservas.CatalogoReservas;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Grelha {
    public static final String PROP_RESERVA_CONFIRMADA_NA_GRELHA = "reservaConfirmadaNaGrelha";

    private String designacao;
    private double indicePreco;
    private List<Lugar> lugares;
    private Optional<TipoDeLugar> tipoPadrao;
    private PropertyChangeSupport support;
    private IEncontrarLugarStrategy estrategiaAlocacao;

    public Grelha(String designacao, double indicePreco) {
        this.designacao = designacao;
        this.indicePreco = indicePreco;
        this.lugares = new ArrayList<>();
        this.tipoPadrao = Optional.empty();
        this.support = new PropertyChangeSupport(this);
        this.estrategiaAlocacao = EncontrarLugarStrategyFactory.getInstance().getEncontrarLugarStrategy();
    }
    
    /**
     * Cria lugares na grelha conforme dimensões especificadas.
     * 
     * @param altura Número de linhas
     * @param largura Número de colunas
     * @param tipoPadrao Tipo padrão para os lugares (opcional)
     * @throws IllegalStateException Se não houver tipo padrão definido
     */
    public void criarLugares(int altura, int largura, Optional<TipoDeLugar> tipoPadrao) {
        this.tipoPadrao = tipoPadrao;
        for (int i = 0; i < altura; i++) {
            for (int j = 0; j < largura; j++) {
                TipoDeLugar tipo = tipoPadrao.orElseThrow(() ->
                        new IllegalStateException("Nenhum tipo padrão definido"));
                lugares.add(new Lugar(i, j, tipo, this));
            }
        }
    }

    /**
     * Define o tipo de um lugar específico.
     * 
     * @param linha Posição vertical do lugar
     * @param coluna Posição horizontal do lugar
     * @param tipo Novo tipo para o lugar
     */
    public void definirTipoLugar(int linha, int coluna, TipoDeLugar tipo) {
        lugares.stream()
                .filter(l -> l.getLinha() == linha && l.getColuna() == coluna)
                .findFirst()
                .ifPresent(l -> l.setTipo(tipo));
    }
    
    /**
     * Define o tipo padrão para novos lugares.
     * 
     * @param tipo Tipo padrão a ser definido
     */
    public void definirTipoPadrao(TipoDeLugar tipo) {
        this.tipoPadrao = Optional.of(tipo);
    }

    /**
     * Adiciona um observador para eventos da grelha.
     * 
     * @param listener Observador a ser adicionado
     */
    public void addObserver(PropertyChangeListener listener) {
        support.addPropertyChangeListener(listener);
    }

    /**
     * Remove um observador da grelha.
     * 
     * @param listener Observador a ser removido
     */
    public void removeObserver(PropertyChangeListener listener) {
        support.removePropertyChangeListener(listener);
    }
    
    /**
     * Notifica sobre uma nova reserva na grelha.
     * 
     * @param lugar Lugar que foi reservado
     */
    public void notificarReserva(Lugar lugar) {
        support.firePropertyChange("reserva", null,
                "Lugar " + lugar + " em " + designacao + " foi reservado");
    }

    public void notificarReservaConfirmada() {
       
        support.firePropertyChange(PROP_RESERVA_CONFIRMADA_NA_GRELHA, null, this);
    }

    /**
     * Obtém um lugar disponível usando a estratégia de alocação configurada.
     * 
     * @param tipo Tipo de lugar desejado
     * @param data Data para verificação
     * @param hora Hora para verificação
     * @param catalogoReservas Catálogo de reservas para verificação
     * @return Optional contendo o lugar disponível, se existir
     */
    public Optional<Lugar> getLugarDisponivel(TipoDeLugar tipo, LocalDate data, LocalTime hora, CatalogoReservas catalogoReservas) {
       
        return estrategiaAlocacao.getLugar(this, tipo, data, hora, catalogoReservas);
    }

    /**
     * Retorna todos os lugares da grelha.
     * 
     * @return Lista imutável de lugares
     */
    public List<Lugar> getLugares() {
        return new ArrayList<>(lugares);
    }

    /**
     * Retorna lugares disponíveis de um tipo específico.
     * 
     * @param tipo Tipo de lugar desejado
     * @param data Data para verificação
     * @param hora Hora para verificação
     * @param catalogoReservas Catálogo de reservas para verificação
     * @return Lista de lugares disponíveis
     */
    public List<Lugar> getLugaresDisponiveis(TipoDeLugar tipo, LocalDate data, LocalTime hora, CatalogoReservas catalogoReservas) {
        return lugares.stream()
                .filter(lugar -> lugar.getTipo().equals(tipo) && lugar.isDisponivel(data, hora, catalogoReservas))
                .collect(Collectors.toList());
    }

    /**
     * Retorna lugares ocupados em um horário específico.
     * 
     * @param data Data para verificação
     * @param hora Hora para verificação
     * @param catalogoReservas Catálogo de reservas para verificação
     * @return Lista de lugares ocupados
     */
    public List<Lugar> getLugaresOcupados(LocalDate data, LocalTime hora, CatalogoReservas catalogoReservas) {
        return lugares.stream()
                .filter(lugar -> !lugar.isDisponivel(data, hora, catalogoReservas))
                .collect(Collectors.toList());
    }

    public String getDesignacao() {
        return designacao;
    }

    public double getIndicePreco() {
        return indicePreco;
    }

    @Override
    public String toString() {
        return designacao;
    }
}