package model;

public enum FitResult {
    FITS("Можно положить"),
    TOO_LONG("Длина слишком большая"),
    TOO_WIDE("Ширина слишком большая"),
    TOO_HIGH("Высота слишком большая");

    private final String message;

    // Конструктор enum
    FitResult(String message) {
        this.message = message;
    }

    // Метод для получения сообщения
    public String getMessage() {
        return message;
    }
}

