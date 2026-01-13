package serratec.info4.redes_socias.exception;

public class CustomerNotFoundException extends RuntimeException{
    private static final long serialVersionUID = 1L;

    public CustomerNotFoundException(String message) {
        super(message);
    }
}
