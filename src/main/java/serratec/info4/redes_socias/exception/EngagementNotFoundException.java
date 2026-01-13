package serratec.info4.redes_socias.exception;

public class EngagementNotFoundException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public EngagementNotFoundException(String message) {
        super(message);
    }
}
