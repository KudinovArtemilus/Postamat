package model;

import java.math.BigDecimal;

public record Shipment(Dimensions dimensions, BigDecimal weight, String description) {

// Всё остальное автоматически: геттеры, equals, hashCode
}

