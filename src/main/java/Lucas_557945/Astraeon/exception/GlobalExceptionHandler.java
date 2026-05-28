package Lucas_557945.Astraeon.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice

public class GlobalExceptionHandler {

    @ExceptionHandler(
            MethodArgumentNotValidException.class)

    public ResponseEntity<String> tratarErro(
            MethodArgumentNotValidException ex) {

        return ResponseEntity.badRequest()
                .body("Erro de validação");
    }
}