package serratec.info4.redes_socias.exception;

public class ProfileNotFoundExcpetion extends RuntimeException{
    private static final long serialVersionUID = 1L;

    public ProfileNotFoundExcpetion(String message) {
        super(message);
    }

}
