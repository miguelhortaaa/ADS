package domain.api.exceptions;

public class InvalidCreditCardException extends Exception {

	private static final long serialVersionUID = 1L;

	public InvalidCreditCardException(String str) {
		super(str);
	}

}
