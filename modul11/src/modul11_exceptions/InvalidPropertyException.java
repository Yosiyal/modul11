package modul11_exceptions;

public class InvalidPropertyException extends Exception {

    public InvalidPropertyException() {
        super("Invalid property!");
    }

    public InvalidPropertyException(String message) {
        super(message);
    }
}
