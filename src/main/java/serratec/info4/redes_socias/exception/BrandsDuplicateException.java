package serratec.info4.redes_socias.exception;

public class BrandsDuplicateException extends RuntimeException {
    private static final long serialVersionUID = 1L;
    public BrandsDuplicateException(String message) {
        super(message);
    }
}
