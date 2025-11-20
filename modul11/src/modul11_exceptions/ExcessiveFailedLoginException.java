package modul11_exceptions;

public class ExcessiveFailedLoginException extends Exception {

    public ExcessiveFailedLoginException() {
        super("You have failed to login too many times!");
    }

    public ExcessiveFailedLoginException(String message) {
        super(message);
    }
}
