package serratec.info4.redes_socias.exception;

public class PasswordEqualsPrevious extends RuntimeException {
    private static final long serialVersionUID = 1L;
    public PasswordEqualsPrevious(String message) {
        super(message);
    }
}
