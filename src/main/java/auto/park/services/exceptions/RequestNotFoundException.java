package auto.park.services.exceptions;

public class RequestNotFoundException extends RuntimeException{

    public RequestNotFoundException(String requestName) {
        super("Заявка с названием '" + requestName + "' не найдена");
    }
}
