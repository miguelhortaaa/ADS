package domain.api;

public interface ISessao {
	
	/**
	 * O utilizador autenticado e' cliente final?
	 */
	boolean isClienteFinal();

	/**
	 * O utilizador autenticado e' administrador?
	 */
    boolean isAdministrador();

    /**
	 * O utilizador autenticado e' funcionario?
	 */
    boolean isFuncionario();

	/**
	 * O handler para o caso de uso Criar tipo de lugar
	 * @requires isAdministrador()
	 */
	ICriarTipoDeLugarHandler getCriarTipoDeLugarHandler();
	
	/**
	 * O handler para o caso de uso Criar grelha
	 * @requires isAdministrador()
	 */
	ICriarGrelhaHandler getCriarGrelhaHandler();
	
	/**
	 * O handler para o caso de uso Reservar lugar
	 */
	IReservarLugarHandler getReservarLugarHandler();
	
	/**
	 * O handler para o caso de uso Concluir reserva
	 */
	IConcluirReservaHandler getConcluirReservaHandler();
	
	/**
	 * O handler para o caso de uso Associar grelha
	 * @requires isFuncionario()
	 */
	IAssociarGrelhaHandler getAssociarGrelhaHandler();
	
	/**
	 * O handler para o caso de uso Desassociar grelha
	 * @requires isFuncionario()
	 */
	IDesassociarGrelhaHandler getDesassociarGrelhaHandler();
	
}
