package Adhoc4;

public class NoSuchToyException extends java.lang.Exception {
	String message;
	NoSuchToyException(String message) {
		super(message);
		this.message = message;
	}
}
