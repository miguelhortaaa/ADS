package domain.core.reservas;

public class Pagamento {
    private String numeroCartao;
    private double valor;
    private boolean cativo;
    
    public Pagamento(String numeroCartao, double valor, boolean cativo) {
        this.numeroCartao = numeroCartao;
        this.valor = valor;
        this.cativo = cativo;
    }
    
    public String getNumeroCartao() {
        return numeroCartao;
    }
    
    public double getValor() {
        return valor;
    }
    
    public boolean isCativo() {
        return cativo;
    }
}