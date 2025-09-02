package br.com.gva.imob360.mvpimob360.infraestrutura.web;

import br.com.gva.imob360.mvpimob360.aplicacao.imovel.casodeuso.ImovelNaoEncontradoException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ImovelNaoEncontradoException.class)
    public ResponseEntity<Object> handleImovelNaoEncontrado(ImovelNaoEncontradoException ex, WebRequest request) {
        Map<String, Object> body = Map.of(
                "timestamp", System.currentTimeMillis(),
                "status", HttpStatus.NOT_FOUND.value(),
                "error", "Not Found",
                "message", ex.getMessage()
        );
        return new ResponseEntity<>(body, HttpStatus.NOT_FOUND);
    }
}
