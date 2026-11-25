package auto.park.web;

import auto.park.services.exceptions.RequestNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

@ControllerAdvice
public class RequestErrorHandler {
    @ExceptionHandler(RequestNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String requestNotFound(RequestNotFoundException exception, Model model){
        model.addAttribute("errorMessage", exception.getLocalizedMessage());
        return "error/request-not-found";
    }
}
