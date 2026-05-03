package domain.cartoesdecredito;

public interface ISistemaDeCartoesDeCreditoAdapter {
	
	/**
     * Valida os dados do cartão
     * @param num Número do cartão
     * @param ccv Código de segurança
     * @param mes Mês de expiração
     * @param ano Ano de expiração
     * @return true se válido, false caso contrário
     */
	public boolean validar(String num, int ccv, int mes, int ano);
	
	/**
     * Autoriza/bloqueia um valor no cartão (pré-autorização)
     * @param num Número do cartão
     * @param ccv Código de segurança
     * @param mes Mês de expiração
     * @param ano Ano de expiração
     * @param qt Valor a autorizar
     * @return true se bem sucedido
     */
	public boolean cativar(String num, int ccv, int mes, int ano, double qt);
	
	/**
     * Efetua a cobrança no cartão
     * @param num Número do cartão
     * @param ccv Código de segurança
     * @param mes Mês de expiração
     * @param ano Ano de expiração
     * @param qt Valor a cobrar
     * @return true se bem sucedido
     */
	public boolean retirar(String num, int ccv, int mes, int ano, double qt);
}
