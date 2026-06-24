package com.aula.oop.app.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    // Trata erros de regras de negócio (Ex: ID não encontrado ou Código repetido)
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Map<String, String>> handleRuntimeException(RuntimeException ex) {
        Map<String, String> respostaErro = new HashMap<>();
        respostaErro.put("mensagem", ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(respostaErro);
    }

    // Trata erros de validação de campos (@NotBlank, @Min, @Positive)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        List<String> listaErros = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(erro -> erro.getField() + ": " + erro.getDefaultMessage())
                .toList();

        Map<String, Object> respostaErro = new HashMap<>();
        respostaErro.put("status", HttpStatus.BAD_REQUEST.value());
        respostaErro.put("errosDeValidacao", listaErros);

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(respostaErro);
    }
}