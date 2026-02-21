package ru.kuz.userservice.handlers;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import ru.kuz.common.PersonErrorResponse;
import ru.kuz.common.exception.ResourceNotFoundException;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
//    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ResponseEntity<PersonErrorResponse> handleResourceNotFound(ResourceNotFoundException e,
                                                                      HttpServletRequest request) {

        PersonErrorResponse response = new PersonErrorResponse(
                e.getMessage(),
                LocalDateTime.now(),
                HttpStatus.NOT_FOUND.value(),
                HttpStatus.NOT_FOUND.getReasonPhrase(),
                request.getRequestURI(),      // ← путь запроса
                null,                         // validationErrors
                e.getClass().getSimpleName(), // ← тип исключения
                "Проверьте правильность введённого идентификатора"  // ← подсказка
        );
        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<PersonErrorResponse> handleGenericException(
            Exception e,
            HttpServletRequest request) {

        PersonErrorResponse response = new PersonErrorResponse(
                "Внутренняя ошибка сервера",
                LocalDateTime.now(),
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase(),
                request.getRequestURI(),
                null,
                e.getClass().getSimpleName(),
                "Пожалуйста, попробуйте позже или обратитесь к администратору"
        );

        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}


