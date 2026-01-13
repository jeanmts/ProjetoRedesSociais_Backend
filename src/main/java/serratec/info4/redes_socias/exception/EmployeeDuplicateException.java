package serratec.info4.redes_socias.exception;

public class EmployeeDuplicateException extends RuntimeException{
    private static final long serialVersionUID = 1L;

    public EmployeeDuplicateException(String message) {
        super(message);
    }
}
