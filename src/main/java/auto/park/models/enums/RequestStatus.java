package auto.park.models.enums;

public enum RequestStatus {

    PENDING("На рассмотрении"),
    APPROVED("Одобрена"),
    IN_PROGRESS("В процессе"),
    COMPLETED("Завершена"),
    CANCELLED("Отменена");

    private final String displayName;

    RequestStatus(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}