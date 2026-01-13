package serratec.info4.redes_socias.exception;

public class CustomerDuplicateException extends RuntimeException{
    private static final long serialVersionUID = 1L;

    public CustomerDuplicateException(String message) {
        super(message);
    }
}
