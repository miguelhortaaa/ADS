package domain.api.wrappers;

public class Combinacao {
	private String grelha;
	private String tipoDeLugar;
	private double preco;
	private int disponibilidade;
	
	public Combinacao(String grelha, String tipo, double p) {
		this.grelha = grelha;
		this.tipoDeLugar = tipo;
		this.preco = p;
		this.disponibilidade = 1;
	}
	
    /**
     * Obtém a designação da grelha.
     * @return a grelha associada a esta combinação
     */
	public String getGrelha() {
		return grelha;
	}
	
	/**
     * Obtém o tipo de lugar.
     * @return o tipo de lugar associado a esta combinação
     */
	public String getTipoDeLugar() {
		return tipoDeLugar;
	}
	
	/**
     * Obtém o preço do lugar.
     * @return o preço associado a esta combinação
     */
	public double getPreco() {
		return preco;
	}
	
	/**
     * Obtém a disponibilidade atual.
     * @return o número de lugares disponíveis desta combinação
     */
	public int getDisponibilidade() {
		return disponibilidade;
	}
	
	/**
     * Incrementa a disponibilidade desta combinação em 1 unidade.
     * @ensures getDisponibilidade() == \old(getDisponibilidade()) + 1
     */
	public void aumentaDisponibilidade() {
		disponibilidade++;
	}
	
	/**
     * Retorna uma representação textual desta combinação no formato:
     * "Grelha | Tipo de Lugar | Preço € | Disponibilidade livres"
     * @return string formatada com os dados da combinação
     */
	public String toString() {
		return this.getGrelha() + " | " + this.getTipoDeLugar() + " | " + 
	           this.getPreco() + " € | " + this.getDisponibilidade() + " livres";
	}
}
