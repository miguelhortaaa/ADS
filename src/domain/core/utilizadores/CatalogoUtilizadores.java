package domain.core.utilizadores;

import java.time.LocalTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class CatalogoUtilizadores {
    private Map<String, Utilizador> utilizadores;
    
    public CatalogoUtilizadores() {
        this.utilizadores = new HashMap<>();
    }
    
    /**
     * Registra um novo administrador no sistema.
     * 
     * @param username Nome de utilizador único
     * @param password Senha do administrador
     * @throws IllegalArgumentException Se username ou password forem nulos/vazios
     * @requires username != null && !username.isEmpty() && 
     *           password != null && !password.isEmpty()
     * @ensures utilizadores.containsKey(username)
     */
    public void registarAdmin(String username, String password) {
        utilizadores.put(username, new Administrador(username, password));
    }
    
    /**
     * Registra um novo funcionário no sistema.
     * 
     * @param username Nome de utilizador único
     * @param password Senha do funcionário
     * @param horaEntrada Horário de entrada do funcionário
     * @param horaSaida Horário de saída do funcionário
     * @throws IllegalArgumentException Se qualquer parâmetro for inválido
     * @requires username != null && !username.isEmpty() && 
     *           password != null && !password.isEmpty() &&
     *           horaEntrada != null && horaSaida != null
     * @ensures utilizadores.containsKey(username)
     */
    public void registarFuncionario(String username, String password, 
                                  LocalTime horaEntrada, LocalTime horaSaida) {
        utilizadores.put(username, new Funcionario(username, password, horaEntrada, horaSaida));
    }
    
    /**
     * Registra um novo cliente final no sistema.
     * 
     * @param username Nome de utilizador único
     * @param password Senha do cliente
     * @throws IllegalArgumentException Se username ou password forem nulos/vazios
     * @requires username != null && !username.isEmpty() && 
     *           password != null && !password.isEmpty()
     * @ensures utilizadores.containsKey(username)
     */
    public void registarClienteFinal(String username, String password) {
        utilizadores.put(username, new ClienteFinal(username, password));
    }
    
    /**
     * Autentica um utilizador no sistema.
     * 
     * @param username Nome de utilizador
     * @param password Senha para verificação
     * @return true se as credenciais forem válidas, false caso contrário
     * @requires username != null && password != null
     * @ensures \result == utilizadores.containsKey(username) && 
     *          utilizadores.get(username).tryLogin(password)
     */
    public boolean autenticar(String username, String password) {
        return Optional.ofNullable(utilizadores.get(username))
            .map(u -> u.tryLogin(password))
            .orElse(false);
    }
    
    /**
     * Obtém um utilizador pelo seu username.
     * 
     * @param username Nome de utilizador
     * @return Optional contendo o utilizador encontrado ou vazio
     * @requires username != null
     * @ensures \result != null
     */
    public Optional<Utilizador> getUtilizador(String username) {
        return Optional.ofNullable(utilizadores.get(username));
    }
    
    /**
     * Valida credenciais de utilizador.
     * 
     * @param username Nome de utilizador
     * @param password Senha
     * @throws IllegalArgumentException Se as credenciais forem inválidas
     */
    public Optional<ClienteFinal> getCliente(String username) {
        return Optional.ofNullable(utilizadores.get(username))
            .filter(u -> u instanceof ClienteFinal)
            .map(u -> (ClienteFinal) u);
    }
}