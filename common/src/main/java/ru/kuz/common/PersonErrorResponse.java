package ru.kuz.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)  // не включать null-поля в JSON
public class PersonErrorResponse {
    private String message;
    private LocalDateTime timestamp;
    private Integer status;           // HTTP статус код
    private String error;              // название ошибки (например, "Not Found")
    private String path;               // URL, на котором произошла ошибка
    private Map<String, String> validationErrors;  // для ошибок валидации
    private String exceptionType;      // класс исключения
    private String suggestion;         // подсказка пользователю
}