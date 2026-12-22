package io.hammerhall.streamforge.domain.store;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;

/**
 * Возврат товара по строке заказа. Имя — с приставкой: {@code return} в Java занято.
 *
 * @param id          номер возврата
 * @param orderId     номер заказа
 * @param lineNo      номер строки заказа
 * @param qty         сколько штук вернули — не больше, чем в строке
 * @param requestedAt момент заявки
 * @param receivedAt  товар дошёл до магазина; {@code null} — ещё едет
 * @param reason      причина
 * @param condition   состояние товара; {@code null} — ещё едет
 * @param decision    решение; {@code null} — ещё не решено
 * @param refund      вернули денег, ₽: больше нуля — только при решении {@code REFUND}; {@code null} — ещё не решено
 */
public record OrderReturn(int id, int orderId, int lineNo, int qty, Instant requestedAt, Instant receivedAt,
                          ReturnReason reason, ReturnCondition condition, ReturnDecision decision, BigDecimal refund) {
    public OrderReturn {
        Objects.requireNonNull(requestedAt, "requestedAt");
        Objects.requireNonNull(reason, "reason");
    }
}
