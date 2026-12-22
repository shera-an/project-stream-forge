package io.hammerhall.streamforge.domain.store;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;

/**
 * Вебхук платёжного шлюза — одна доставка уведомления о событии платежа. Приёмник ответил ошибкой (5xx) — шлюз
 * присылает то же событие ещё раз, и попытка растёт. Одно событие может прийти и дважды подряд после успешного ответа,
 * а порядок событий одного платежа не обещан.
 *
 * @param id           номер доставки: растёт вместе со временем получения
 * @param eventId      номер события шлюза: у повторной доставки — тот же
 * @param type         тип события
 * @param paymentId    номер платежа
 * @param orderId      номер заказа
 * @param attempt      попытка доставки: 1, 2, …
 * @param sentAt       отправлено шлюзом, до секунды
 * @param receivedAt   получено магазином, до миллисекунды
 * @param responseCode что ответил магазин: 200 — принято, 5xx — ошибка
 * @param amount       сумма события, ₽; положительна и у возврата
 */
public record PaymentWebhook(int id, String eventId, PaymentEventType type, int paymentId, int orderId, int attempt,
                             Instant sentAt, Instant receivedAt, int responseCode, BigDecimal amount) {
    public PaymentWebhook {
        Objects.requireNonNull(eventId, "eventId");
        Objects.requireNonNull(type, "type");
        Objects.requireNonNull(sentAt, "sentAt");
        Objects.requireNonNull(receivedAt, "receivedAt");
        Objects.requireNonNull(amount, "amount");
    }
}
