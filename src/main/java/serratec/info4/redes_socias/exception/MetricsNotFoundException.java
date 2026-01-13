package serratec.info4.redes_socias.exception;

public class MetricsNotFoundException extends RuntimeException {
    private static final long serialVersionUID = 1L;
    public MetricsNotFoundException(String message) {
        super(message);
    }
}
