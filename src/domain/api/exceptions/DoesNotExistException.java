package domain.api.exceptions;

public class DoesNotExistException extends Exception {

	private static final long serialVersionUID = 1L;

	public DoesNotExistException(String str) {
		super(str);
	}

}
