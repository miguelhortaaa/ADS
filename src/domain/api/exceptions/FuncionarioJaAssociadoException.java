package domain.api.exceptions;

public class FuncionarioJaAssociadoException extends Exception {

    public FuncionarioJaAssociadoException(String message) {
        super(message);
    }

    public FuncionarioJaAssociadoException(String message, Throwable cause) {
        super(message, cause);
    }
}
