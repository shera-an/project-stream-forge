package io.hammerhall.streamforge.domain.store;

/**
 * Статус заказа. Обычный путь — {@link #CREATED} → {@link #PAID} → {@link #ASSEMBLING} (собирают) → {@link #ASSEMBLED}
 * (собран) → {@link #SHIPPED} (отправлен) → {@link #READY_FOR_PICKUP} (ждёт в пункте выдачи — только у самовывоза) →
 * {@link #DELIVERED}. {@link #CANCELLED} — отменён, {@link #RETURNED} — получен и возвращён целиком.
 *
 * <p>Бывает не по порядку: при оплате при получении статуса {@code PAID} в пути нет; собранный заказ пересобирают
 * ({@code ASSEMBLED → ASSEMBLING}), отправленный возвращается на склад ({@code SHIPPED → ASSEMBLED}) или едет в другой
 * пункт выдачи ({@code READY_FOR_PICKUP → SHIPPED}).
 */
public enum OrderStatus {
    CREATED("created"),
    PAID("paid"),
    ASSEMBLING("assembling"),
    ASSEMBLED("assembled"),
    SHIPPED("shipped"),
    READY_FOR_PICKUP("ready_for_pickup"),
    DELIVERED("delivered"),
    CANCELLED("cancelled"),
    RETURNED("returned");

    private final String label;

    OrderStatus(String label) {
        this.label = label;
    }

    /** Как статус записан в данных. */
    public String label() {
        return label;
    }

    /** Статус по записи в данных: {@code ready_for_pickup} → {@link #READY_FOR_PICKUP}. */
    public static OrderStatus of(String label) {
        for (OrderStatus value : values()) {
            if (value.label.equals(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Нет такого статуса заказа: " + label);
    }
}
