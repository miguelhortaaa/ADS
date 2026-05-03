package domain.api;

@FunctionalInterface
public interface INotificacaoReceiver {
	
	/**
	 * Recebe informacao sobre o lugar reservado e atua em
	 * conformidade
	 * @param infoLugar - a descricao do lugar reservado
	 */
	void notificar(String infoLugar);
}
