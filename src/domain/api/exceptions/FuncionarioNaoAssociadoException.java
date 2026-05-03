package domain.api.exceptions;

public class FuncionarioNaoAssociadoException extends Exception {

    public FuncionarioNaoAssociadoException(String message) {
        super(message);
    }

    public FuncionarioNaoAssociadoException(String message, Throwable cause) {
        super(message, cause);
    }
}
