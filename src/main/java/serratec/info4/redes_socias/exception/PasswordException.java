package serratec.info4.redes_socias.exception;

public class PasswordException extends RuntimeException{
    private static final long serialVersionUID = 1L;

    public PasswordException(String mensagem) {
        super(mensagem);
    }
}
