package com.flora.investment.config;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.HttpMediaTypeNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.method.annotation.HandlerMethodValidationException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import com.flora.investment.dto.output.ErrorOutputDTO;
import com.flora.investment.infrastructure.exceptions.InvestmentException;

import jakarta.servlet.http.HttpServletRequest;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(InvestmentException.class)
    public ResponseEntity<ErrorOutputDTO> handleInvestmentException(InvestmentException ex) {
        return ResponseEntity
                .status(ex.getStatus())
                .body(new ErrorOutputDTO(
                        ex.getStatus().value(),
                        ex.getStatus().getReasonPhrase(),
                        ex.getMessage()));
    }

    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<ErrorOutputDTO> handleNotFound(
            NoResourceFoundException ex, HttpServletRequest request) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(new ErrorOutputDTO(
                        404,
                        "Not Found",
                        "Rota não encontrada: " + request.getRequestURI()));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorOutputDTO> handleValidation(MethodArgumentNotValidException ex) {
        List<String> errors = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(f -> "Campo '" + f.getField() + "': " + f.getDefaultMessage())
                .toList();

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(new ErrorOutputDTO(
                        400,
                        "Bad Request",
                        String.join(", ", errors)));
    }

    @ExceptionHandler(HttpMediaTypeNotSupportedException.class)
    public ResponseEntity<ErrorOutputDTO> handleUnsupportedMediaType(
            HttpMediaTypeNotSupportedException ex) {
        return ResponseEntity
                .status(HttpStatus.UNSUPPORTED_MEDIA_TYPE)
                .body(new ErrorOutputDTO(
                        415,
                        "Unsupported Media Type",
                        "Content-Type inválido. Use 'application/json'"));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorOutputDTO> handleException(
            HttpMediaTypeNotSupportedException ex) {
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ErrorOutputDTO(
                        HttpStatus.INTERNAL_SERVER_ERROR.value(),
                        "Internal Server Error",
                        "Ocorreu um erro no sistema, tente novamente mais tarde"));
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErrorOutputDTO> handleBadRequest(
            MethodArgumentTypeMismatchException ex) {

        String mensagem = String.format(
                "O parâmetro '%s' recebeu um valor inválido: '%s'",
                ex.getName(),
                ex.getValue());

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(new ErrorOutputDTO(
                        HttpStatus.BAD_REQUEST.value(),
                        "Bad Request",
                        mensagem));
    }

    @ExceptionHandler(HandlerMethodValidationException.class)
    public ResponseEntity<ErrorOutputDTO> handleParamValidation(
            HandlerMethodValidationException ex) {

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(new ErrorOutputDTO(400, "Bad Request", "Parâmetros inválidos na requisição"));
    }
}