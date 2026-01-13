package serratec.info4.redes_socias.exception;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@ControllerAdvice
public class ControllerExceptionHandler extends ResponseEntityExceptionHandler {

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        List<String> erros = new ArrayList<>();
        for (FieldError fieldError: ex.getBindingResult().getFieldErrors()) {
            erros.add(fieldError.getField() + ": " + fieldError.getDefaultMessage());
        }
        ErroResposta erroResposta = new ErroResposta(status.value(), "Existem campos invalidos, confira o preenchimento!", LocalDateTime.now(), erros);
        return this.handleExceptionInternal(ex,erroResposta, headers, status, request);
    }

    @ExceptionHandler(PasswordException.class)
    protected ResponseEntity<Object> handleSenhaException(PasswordException ex) {
        return ResponseEntity.unprocessableEntity().body(ex.getMessage());
    }

    @ExceptionHandler(EmployeeNotFoundException.class)
    protected ResponseEntity<Object> handleEmployeeNotFound(EmployeeNotFoundException ex) {
        return ResponseEntity.unprocessableEntity().body(ex.getMessage());
    }

    @ExceptionHandler(CustomerNotFoundException.class)
    protected ResponseEntity<Object> handleCustomerNotFound(CustomerNotFoundException ex) {
        return ResponseEntity.unprocessableEntity().body(ex.getMessage());
    }

    @ExceptionHandler(CustomerDuplicateException.class)
    protected ResponseEntity<Object> handleCustomerDuplicate(CustomerDuplicateException ex) {
        return ResponseEntity.unprocessableEntity().body(ex.getMessage());
    }
    @ExceptionHandler(ProfileNotFoundExcpetion.class)
    protected ResponseEntity<Object> handleCustomerDuplicate(ProfileNotFoundExcpetion ex) {
        return ResponseEntity.unprocessableEntity().body(ex.getMessage());
    }
    @ExceptionHandler(EmployeeDuplicateException.class)
    protected ResponseEntity<Object> handleEmployeeDuplicate(EmployeeDuplicateException ex) {
        return ResponseEntity.unprocessableEntity().body(ex.getMessage());
    }
    @ExceptionHandler(EnumValidationException.class)
    protected ResponseEntity<Object> handleEmployeeDuplicate(EnumValidationException ex) {
        return ResponseEntity.unprocessableEntity().body(ex.getMessage());
    }

    @ExceptionHandler(BrandsNotFoundException.class)
    protected ResponseEntity<Object> handleEmployeeDuplicate(BrandsNotFoundException ex) {
        return ResponseEntity.unprocessableEntity().body(ex.getMessage());
    }

    @ExceptionHandler(BrandsDuplicateException.class)
    protected ResponseEntity<Object> handleEmployeeDuplicate(BrandsDuplicateException ex) {
        return ResponseEntity.unprocessableEntity().body(ex.getMessage());
    }

    @ExceptionHandler(UserNotFoundException.class)
    protected ResponseEntity<Object> handleEmployeeDuplicate(UserNotFoundException ex) {
        return ResponseEntity.unprocessableEntity().body(ex.getMessage());
    }

    @ExceptionHandler(TokenValidationException.class)
    protected ResponseEntity<Object> handleEmployeeDuplicate(TokenValidationException ex) {
        return ResponseEntity.unprocessableEntity().body(ex.getMessage());
    }

    @ExceptionHandler(PasswordEqualsPrevious.class)
    protected ResponseEntity<Object> handleEmployeeDuplicate(PasswordEqualsPrevious ex) {
        return ResponseEntity.unprocessableEntity().body(ex.getMessage());
    }

    @ExceptionHandler(MetricsNotFoundException.class)
    protected ResponseEntity<Object> handleEmployeeDuplicate(MetricsNotFoundException ex) {
        return ResponseEntity.unprocessableEntity().body(ex.getMessage());
    }
    @ExceptionHandler(EngagementNotFoundException.class)
    protected ResponseEntity<Object> handleEmployeeDuplicate(EngagementNotFoundException ex) {
        return ResponseEntity.unprocessableEntity().body(ex.getMessage());
    }

    @ExceptionHandler(ImageException.class)
    protected ResponseEntity<Object> handleEmployeeDuplicate(ImageException ex) {
        return ResponseEntity.unprocessableEntity().body(ex.getMessage());
    }

    @ExceptionHandler(CampaignNotFoundException.class)
    protected ResponseEntity<Object> handleEmployeeDuplicate(CampaignNotFoundException ex) {
        return ResponseEntity.unprocessableEntity().body(ex.getMessage());
    }

}
