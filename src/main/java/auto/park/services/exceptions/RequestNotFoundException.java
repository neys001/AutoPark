package auto.park.services.exceptions;

import java.util.UUID;

public class RequestNotFoundException extends RuntimeException{

    public RequestNotFoundException(UUID id) {
        super("Заявка с идентификатором '" + id + "' не найдена");
    }
}
