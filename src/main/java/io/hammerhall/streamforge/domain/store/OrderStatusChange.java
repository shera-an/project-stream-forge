package io.hammerhall.streamforge.domain.store;

import java.time.Instant;
import java.util.Objects;

/**
 * Переход заказа в новый статус — строка журнала статусов. Первый переход заказа — всегда {@link OrderStatus#CREATED}.
 *
 * @param orderId номер заказа
 * @param seq     номер перехода в заказе: 1, 2, …
 * @param at      момент перехода
 * @param status  новый статус
 */
public record OrderStatusChange(int orderId, int seq, Instant at, OrderStatus status) {
    public OrderStatusChange {
        Objects.requireNonNull(at, "at");
        Objects.requireNonNull(status, "status");
    }
}
