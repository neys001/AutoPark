package auto.park.web.api;

import auto.park.dto.ApiErrorResponse;
import auto.park.services.exceptions.RequestNotFoundException;

import org.springframework.core.annotation.Order;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.method.annotation.HandlerMethodValidationException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.util.LinkedHashMap;
import java.util.Map;

import static org.springframework.http.HttpStatus.*;

@Order(0)
@RestControllerAdvice(
        assignableTypes = TripRequestRestController.class
)
public class RequestApiExceptionHandler {

    @ExceptionHandler(RequestNotFoundException.class)
    @ResponseStatus(NOT_FOUND)
    public ApiErrorResponse missing(
            RequestNotFoundException ex
    ) {
        return new ApiErrorResponse(
                404,
                ex.getMessage(),
                Map.of()
        );
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(BAD_REQUEST)
    public ApiErrorResponse invalid(
            MethodArgumentNotValidException ex
    ) {
        Map<String, String> fields = new LinkedHashMap<>();

        for (var error : ex.getBindingResult().getFieldErrors()) {

            fields.putIfAbsent(
                    error.getField(),
                    error.getDefaultMessage()
            );
        }

        return new ApiErrorResponse(
                400,
                "Проверьте поля заявки",
                fields
        );
    }

    @ExceptionHandler({
            HttpMessageNotReadableException.class,
            MethodArgumentTypeMismatchException.class,
            HandlerMethodValidationException.class
    })
    @ResponseStatus(BAD_REQUEST)
    public ApiErrorResponse badInput() {

        return new ApiErrorResponse(
                400,
                "Проверьте JSON, UUID и параметры страницы",
                Map.of()
        );
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    @ResponseStatus(CONFLICT)
    public ApiErrorResponse conflict() {

        return new ApiErrorResponse(
                409,
                "Нарушено ограничение базы данных",
                Map.of()
        );
    }
}
