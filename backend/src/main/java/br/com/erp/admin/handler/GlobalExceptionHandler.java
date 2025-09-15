package br.com.erp.admin.handler;

import br.com.erp.admin.exception.QuantidadeUsuariosExcedidaException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(QuantidadeUsuariosExcedidaException.class)
    public ResponseEntity<String> handleQuantidadeUsuariosExcedida(QuantidadeUsuariosExcedidaException ex) {
        return ResponseEntity
                .status(HttpStatus.PAYMENT_REQUIRED) // 402
                .body(ex.getMessage());
    }
}
