package domain.api;

import java.util.Optional;

public interface ISeatSeller {

	IRegistarUtilizadorHandler getRegistarUtilizadorHandler();
	
	/**
	 * Tenta autenticar um utilizador com um username e password. No caso da 
	 * autenticacao estar correta, devolve uma sessao, a partir da qual 
	 * se podem obter os handlers dos casos de uso que necessitam da autenticacao
	 * @param u - Username do utilizador
	 * @param p - Password do utilizador
	 * @requires u != null && p != null
	 * @return Um objeto do tipo ISessao se um utilizador de nome u e password p
	 *         existir
	 */
	Optional<ISessao> autenticar(String u, String p);
}
