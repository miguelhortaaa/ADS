package domain.core.utilizadores;

import java.util.ArrayList;
import java.util.List;
import domain.core.pagamentos.CartaoCredito;
import domain.core.reservas.Pagamento;
import domain.core.reservas.Reserva;

public abstract class Utilizador {
    private String username;
    private String password;
    
    private List<CartaoCredito> cartoes = new ArrayList<>();
    private List<Pagamento> pagamentos = new ArrayList<>();
    private List<Reserva> reservas = new ArrayList<>();
    
    
    public Utilizador(String u, String p) {
        this.username = u;
        this.password = p;
    }
    
    /**
     * Tenta autenticar o utilizador com uma senha.
     * 
     * @param password Senha a verificar
     * @return true se a senha coincidir, false caso contrário
     * @requires password != null
     * @ensures \result == this.password.equals(password)
     */
    public boolean tryLogin(String password) {
        return this.password.equals(password);
    }
    
    /**
     * Adiciona um cartão de crédito ao perfil do utilizador.
     * 
     * @param cartao Cartão a ser adicionado
     * @throws IllegalArgumentException Se o cartão for nulo
     * @requires cartao != null
     * @ensures getCartoes().contains(cartao)
     */
    public void adicionarCartaoCredito(CartaoCredito cartao) {
        if (cartao == null) {
            throw new IllegalArgumentException("Cartão de crédito não pode ser nulo");
        }
        this.cartoes.add(cartao);
    }
    
    /**
     * Regista um novo pagamento associado ao utilizador.
     * 
     * @param p Pagamento a ser registado
     * @throws IllegalArgumentException Se o pagamento for nulo
     * @throws IllegalStateException Se não houver cartões registados
     * @requires p != null && !getCartoes().isEmpty()
     * @ensures getPagamentos().contains(p) && 
     *          getCartoes().get(getCartoes().size()-1).getPagamentosAssociados().contains(p)
     */
    public void registarPagamento(Pagamento p) {
        if (p == null) {
            throw new IllegalArgumentException("Pagamento não pode ser nulo");
        }
        if (cartoes.isEmpty()) {
            throw new IllegalStateException("Nenhum cartão de crédito registado");
        }
        
        pagamentos.add(p);
        cartoes.get(cartoes.size()-1).associarPagamento(p);
    }
    
    /**
     * Adiciona uma reserva ao histórico do utilizador.
     * 
     * @param reserva Reserva a ser adicionada
     * @throws IllegalArgumentException Se a reserva for nula
     * @requires reserva != null
     * @ensures getReservas().contains(reserva)
     */
    public void adicionarReserva(Reserva reserva) {
        if (reserva == null) {
            throw new IllegalArgumentException("Reserva não pode ser nula");
        }
        this.reservas.add(reserva);
    }
    
    
    public String getUsername() {
        return username;
    }
    
    public List<CartaoCredito> getCartoes() {
        return new ArrayList<>(cartoes); 
    }
    
    public List<Pagamento> getPagamentos() {
        return new ArrayList<>(pagamentos);
    }
    
    public List<Reserva> getReservas() {
        return new ArrayList<>(reservas);
    }
}