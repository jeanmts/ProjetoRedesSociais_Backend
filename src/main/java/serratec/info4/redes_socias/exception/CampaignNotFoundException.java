package serratec.info4.redes_socias.exception;

public class CampaignNotFoundException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public CampaignNotFoundException(String message) {
        super(message);
    }
}
