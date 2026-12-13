package util;

public class InvalidValueException extends Exception {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static final String 
		DEFAULT_NO_DESCRIPTION = "Invalid value provided for function;%n".formatted(),
		DEFAULT_MESSAGE_ADD = "Invalid value provided:%n%3s%%s".formatted("");
	
	public InvalidValueException() {
		super(DEFAULT_NO_DESCRIPTION);
	}

	public InvalidValueException(String message) {
		super(DEFAULT_MESSAGE_ADD.formatted(message));
	}

	public InvalidValueException(Throwable cause) {
		super(DEFAULT_NO_DESCRIPTION, cause);
	}

	public InvalidValueException(String message, Throwable cause) {
		super(DEFAULT_MESSAGE_ADD.formatted(message), cause);
	}

	public InvalidValueException(String message, Throwable cause, boolean enableSuppression,
			boolean writableStackTrace) {
		super(message, cause, enableSuppression, writableStackTrace);
	}

}
